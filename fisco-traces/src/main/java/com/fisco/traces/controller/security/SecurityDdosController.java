package com.fisco.traces.controller.security;

import com.fisco.common.core.controller.BaseController;
import com.fisco.common.core.domain.AjaxResult;
import com.fisco.common.core.redis.RedisCache;
import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.ip.IpUtils;
import com.fisco.traces.domain.IPInfo;
import com.fisco.traces.service.MailService;
import com.fisco.traces.utils.TimeStampFormatUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.text.SimpleDateFormat;
import java.text.ParseException;

@RestController
@RequestMapping("/security")
public class SecurityDdosController extends BaseController {
    private static final Logger log = LoggerFactory.getLogger(SecurityDdosController.class);

    // 访问频率限制：每分钟最多允许30次访问
    private static final int RATE_LIMIT_PER_MINUTE = 30;
    // IP黑名单过期时间（分钟）
    private static final int BLACKLIST_EXPIRE_MINUTES = 30;
    // 触发黑名单的访问次数阈值（短时间内访问2000次）
    private static final int BLACKLIST_THRESHOLD = 1000;
    // 高频访问邮件通知阈值（与黑名单阈值相同）
    private static final int HIGH_FREQUENCY_THRESHOLD = 1000;
    // 短时间访问统计的过期时间（分钟）
    private static final int SHORT_TERM_EXPIRE_MINUTES = 10;
    // 系统防护状态缓存键
    private static final String SYSTEM_PROTECTION_KEY = "system:protection:status";
    // IP地址正则表达式
    private static final Pattern IP_PATTERN = Pattern.compile(
        "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$");

    // 本地缓存：统计IP高频访问次数
    private static final ConcurrentHashMap<String, AtomicInteger> ipAccessCountMap = new ConcurrentHashMap<>();
    // 本地缓存：记录已发送邮件的IP，避免重复发送
    private static final ConcurrentHashMap<String, Boolean> emailSentMap = new ConcurrentHashMap<>();

    @Autowired
    private RedisCache redisCache;

    @Autowired
    private MailService mailService;

    @GetMapping("/test")
    public AjaxResult testEndpoint(HttpServletRequest request) {
        try {

            String ipAddress = IpUtils.getIpAddr(request);

            IPInfo ipInfo = new IPInfo();
            ipInfo.setIp(ipAddress);
            ipInfo.setAddress("中国");
            ipInfo.setTime(TimeStampFormatUtil.format(System.currentTimeMillis(),"yyyy-MM-dd HH:mm:ss"));

            // 检查IP是否在黑名单中
            String blacklistKey = "blacklist:" + ipAddress;
            Object blacklistObj = redisCache.getCacheObject(blacklistKey);

            // 功能3：如果IP已在黑名单中，直接拦截，不发送邮件
            if (blacklistObj instanceof Boolean && (Boolean) blacklistObj) {
                // 如果是旧的Boolean类型且为true，则转换为新格式
                redisCache.setCacheObject(blacklistKey, ipInfo, BLACKLIST_EXPIRE_MINUTES, TimeUnit.MINUTES);
                log.warn("【功能3执行】黑名单IP访问被拦截: {}，已发送过邮件，不再重复发送", ipInfo.getIp());
                return AjaxResult.error("您的IP已被临时封禁，请稍后再试");
            } else if (blacklistObj instanceof IPInfo) {
                // 如果是新的IPInfo类型，直接拦截
                log.warn("【功能3执行】黑名单IP访问被拦截: {}，已发送过邮件，不再重复发送", ipInfo.getIp());
                return AjaxResult.error("您的IP已被临时封禁，请稍后再试");
            }

            // 访问频率计数（每分钟）
            String rateKey = "rate:" + ipAddress;
            // 短时间访问计数（用于黑名单判断）
            String shortTermKey = "short_term:" + ipAddress;

            // 增加每分钟访问计数
            Long count = redisCache.getCacheObject(rateKey);
            if (count == null) {
                count = 1L;
                redisCache.setCacheObject(rateKey, count, 1, TimeUnit.MINUTES);
            } else {
                count++;
                redisCache.setCacheObject(rateKey, count, 1, TimeUnit.MINUTES);
            }

            // 增加短时间访问计数（用于黑名单和邮件通知判断）
            Long shortTermCount = redisCache.getCacheObject(shortTermKey);
            if (shortTermCount == null) {
                shortTermCount = 1L;
                redisCache.setCacheObject(shortTermKey, shortTermCount, SHORT_TERM_EXPIRE_MINUTES, TimeUnit.MINUTES);
                log.debug("初始化短时间访问计数: IP={}, count=1", ipAddress);
            } else {
                shortTermCount++;
                redisCache.setCacheObject(shortTermKey, shortTermCount, SHORT_TERM_EXPIRE_MINUTES, TimeUnit.MINUTES);
                log.debug("更新短时间访问计数: IP={}, count={}", ipAddress, shortTermCount);
            }

            // 本地缓存统计IP高频访问次数（用于邮件发送控制）
            AtomicInteger localCount = ipAccessCountMap.computeIfAbsent(ipAddress, k -> new AtomicInteger(0));
            int currentLocalCount = localCount.incrementAndGet();

            // 添加调试日志
            if (shortTermCount % 500 == 0) {
                log.warn("IP {} 短时间访问次数已达到: {}, 黑名单阈值: {}", ipAddress, shortTermCount, BLACKLIST_THRESHOLD);
            }

            // 功能1和2：检查是否达到黑名单阈值（2000次）
            if (shortTermCount >= BLACKLIST_THRESHOLD) {
                log.error("IP: {} 短时间内访问次数过多: {}，已被加入黑名单", ipInfo.getIp(), shortTermCount);

                // 功能1：自动拦截当前IP地址（加入黑名单）
                redisCache.setCacheObject(blacklistKey, ipInfo, BLACKLIST_EXPIRE_MINUTES, TimeUnit.MINUTES);
                log.warn("【功能1执行】IP {} 已成功加入黑名单，过期时间: {} 分钟", ipAddress, BLACKLIST_EXPIRE_MINUTES);

                // 设置系统防护状态为true（启用防护）
                redisCache.setCacheObject(SYSTEM_PROTECTION_KEY, true);
                log.warn("【系统防护】检测到DDoS攻击，系统防护状态已设置为: true");

                // 功能2：当IP访问2000次时发送邮件（只发送一次）
                if (!emailSentMap.containsKey(ipAddress)) {
                    try {
                        log.info("准备发送邮件通知，IP: {}", ipAddress);
                        mailService.sendAlterEmail();
                        // 标记该IP已发送邮件，避免重复发送
                        emailSentMap.put(ipAddress, true);
                        log.warn("【功能2执行】检测到IP {} 达到黑名单阈值，已发送邮件通知。短时间访问次数: {}", ipAddress, shortTermCount);
                    } catch (Exception e) {
                        log.error("发送邮件通知失败: IP={}, 错误信息={}", ipAddress, e.getMessage(), e);
                    }
                } else {
                    // 功能3：已发送过邮件，不再重复发送
                    log.info("【功能3执行】IP {} 已发送过邮件，跳过邮件发送", ipAddress);
                }

                return AjaxResult.error("检测到异常访问，您的IP已被临时封禁");
            }

            // 检查是否超过每分钟频率限制
            if (count > RATE_LIMIT_PER_MINUTE) {
                log.warn("检测到频繁访问: IP={}, 每分钟访问次数={}, 短时间总访问次数={}",
                    ipInfo.getIp(), count, shortTermCount);
                return AjaxResult.error("访问过于频繁，请稍后再试");
            }

            // 正常访问记录
            log.info("正常访问: IP={}, 每分钟访问次数={}, 短时间总访问次数={}",
                ipInfo.getIp(), count, shortTermCount);

            return AjaxResult.success("访问成功");
        } catch (Exception e) {
            log.error("访问检查失败", e);
            return AjaxResult.error(e.getMessage());
        }
    }

    /**
     * 解除IP封禁
     * 
     * @param ip 需要解封的IP地址
     * @return 操作结果
     */
    @PostMapping("/unblock")
    public AjaxResult unblockIp(@RequestParam String ip) {
        // 验证IP格式
        if (!IP_PATTERN.matcher(ip).matches()) {
            return AjaxResult.error("无效的IP地址格式");
        }

        // 检查IP是否在黑名单中
        String blacklistKey = "blacklist:" + ip;
        Object blacklistObj = redisCache.getCacheObject(blacklistKey);
        
        if (blacklistObj == null || (blacklistObj instanceof Boolean && !(Boolean) blacklistObj)) {
            return AjaxResult.error("该IP未被封禁");
        }

        try {
            // 删除黑名单记录
            redisCache.deleteObject(blacklistKey);
            // 清除访问计数
            redisCache.deleteObject("rate:" + ip);
            redisCache.deleteObject("short_term:" + ip);

            // 清除本地缓存
            ipAccessCountMap.remove(ip);
            emailSentMap.remove(ip);

            log.info("成功解除IP封禁: {}", ip);
            return AjaxResult.success("已成功解除IP封禁");
        } catch (Exception e) {
            log.error("解除IP封禁失败: {}, 错误: {}", ip, e.getMessage());
            return AjaxResult.error("解除封禁失败，请稍后重试");
        }
    }

    /**
     * 获取当前被封禁的IP列表
     *
     * @return 被封禁的IP列表
     */
    @GetMapping("/blacklist")
    public AjaxResult getBlacklistedIps() {
        try {
            // 获取所有blacklist:开头的key
            Collection<String> blacklistKeys = redisCache.keys("blacklist:*");
            List<IPInfo> blacklistedIps = new ArrayList<>();

            // 遍历所有key，检查是否仍在黑名单中
            for (String key : blacklistKeys) {
                Object blacklistObj = redisCache.getCacheObject(key);
                if (blacklistObj instanceof Boolean && (Boolean) blacklistObj) {
                    // 处理旧数据格式
                    IPInfo ipInfo = new IPInfo();
                    ipInfo.setIp(key.substring("blacklist:".length()));
                    ipInfo.setAddress("未知");
                    ipInfo.setTime(DateUtils.getDate());
                    blacklistedIps.add(ipInfo);
                } else if (blacklistObj instanceof IPInfo) {
                    // 新数据格式
                    blacklistedIps.add((IPInfo) blacklistObj);
                }
            }

            log.info("成功获取黑名单IP列表，共{}个IP", blacklistedIps.size());
            return AjaxResult.success("获取成功", blacklistedIps);
        } catch (Exception e) {
            log.error("获取黑名单IP列表失败: {}", e.getMessage());
            return AjaxResult.error("获取黑名单列表失败");
        }
    }

    /**
     * 获取IP黑名单中最新的一条DDoS IP信息记录
     * 返回最新被封禁的IP信息
     *
     * @return 最新的一条DDoS IP信息记录
     */
    @GetMapping("/blacklist/latest")
    public AjaxResult getLatestDdosIp() {
        try {
            // 获取所有blacklist:开头的key
            Collection<String> blacklistKeys = redisCache.keys("blacklist:*");

            if (blacklistKeys.isEmpty()) {
                log.info("当前没有黑名单IP记录");
                return AjaxResult.success("当前没有黑名单IP记录", null);
            }

            IPInfo latestIpInfo = null;
            String latestTime = null;

            // 遍历所有key，找到最新的一条记录
            for (String key : blacklistKeys) {
                Object blacklistObj = redisCache.getCacheObject(key);
                IPInfo currentIpInfo = null;

                if (blacklistObj instanceof Boolean && (Boolean) blacklistObj) {
                    // 处理旧数据格式
                    currentIpInfo = new IPInfo();
                    currentIpInfo.setIp(key.substring("blacklist:".length()));
                    currentIpInfo.setAddress("未知");
                    currentIpInfo.setTime(DateUtils.getDate());
                } else if (blacklistObj instanceof IPInfo) {
                    // 新数据格式
                    currentIpInfo = (IPInfo) blacklistObj;
                }

                if (currentIpInfo != null) {
                    // 比较时间，找到最新的记录
                    if (latestTime == null || isTimeNewer(currentIpInfo.getTime(), latestTime)) {
                        latestTime = currentIpInfo.getTime();
                        latestIpInfo = currentIpInfo;
                    }
                }
            }

            if (latestIpInfo != null) {
                log.info("成功获取最新DDoS IP记录: IP={}, 时间={}", latestIpInfo.getIp(), latestIpInfo.getTime());
                return AjaxResult.success("获取成功", latestIpInfo);
            } else {
                log.info("没有找到有效的黑名单IP记录");
                return AjaxResult.success("没有找到有效的黑名单IP记录", null);
            }
        } catch (Exception e) {
            log.error("获取最新DDoS IP记录失败: {}", e.getMessage());
            return AjaxResult.error("获取最新DDoS IP记录失败");
        }
    }

    /**
     * 比较两个时间字符串，判断time1是否比time2更新
     *
     * @param time1 时间1
     * @param time2 时间2
     * @return true表示time1比time2更新
     */
    private boolean isTimeNewer(String time1, String time2) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return sdf.parse(time1).after(sdf.parse(time2));
        } catch (ParseException e) {
            // 如果时间解析失败，按字符串比较
            return time1.compareTo(time2) > 0;
        }
    }



    /**
     * 获取DDoS攻击统计信息
     * 包括总攻击次数、黑名单IP数量、最新攻击时间等
     *
     * @return DDoS攻击统计信息
     */
    @GetMapping("/blacklist/statistics")
    public AjaxResult getDdosStatistics() {
        try {
            // 获取所有blacklist:开头的key
            Collection<String> blacklistKeys = redisCache.keys("blacklist:*");
            List<IPInfo> blacklistedIps = new ArrayList<>();

            // 遍历所有key，检查是否仍在黑名单中
            for (String key : blacklistKeys) {
                Object blacklistObj = redisCache.getCacheObject(key);
                if (blacklistObj instanceof Boolean && (Boolean) blacklistObj) {
                    // 处理旧数据格式
                    IPInfo ipInfo = new IPInfo();
                    ipInfo.setIp(key.substring("blacklist:".length()));
                    ipInfo.setAddress("未知");
                    ipInfo.setTime(DateUtils.getDate());
                    blacklistedIps.add(ipInfo);
                } else if (blacklistObj instanceof IPInfo) {
                    // 新数据格式
                    blacklistedIps.add((IPInfo) blacklistObj);
                }
            }

            // 统计信息
            int totalBlacklistedIps = blacklistedIps.size();
            int localCacheCount = ipAccessCountMap.size();
            int emailSentCount = emailSentMap.size();

            // 找到最新的攻击时间
            String latestAttackTime = "无";
            if (!blacklistedIps.isEmpty()) {
                latestAttackTime = blacklistedIps.stream()
                    .map(IPInfo::getTime)
                    .max((time1, time2) -> {
                        try {
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                            return sdf.parse(time1).compareTo(sdf.parse(time2));
                        } catch (ParseException e) {
                            return time1.compareTo(time2);
                        }
                    })
                    .orElse("无");
            }

            // 统计今天的攻击次数
            String today = DateUtils.getDate();
            String todayPrefix = today.substring(0, 10); // yyyy-MM-dd
            long todayAttacks = blacklistedIps.stream()
                .filter(ip -> ip.getTime().startsWith(todayPrefix))
                .count();

            // 构建统计结果
            java.util.Map<String, Object> statistics = new java.util.HashMap<>();
            statistics.put("totalBlacklistedIps", totalBlacklistedIps);
            statistics.put("todayAttacks", todayAttacks);
            statistics.put("latestAttackTime", latestAttackTime);
            statistics.put("localCacheCount", localCacheCount);
            statistics.put("emailSentCount", emailSentCount);
            statistics.put("statisticsTime", DateUtils.getDate());

            log.info("成功获取DDoS攻击统计信息: 总黑名单IP数={}, 今日攻击数={}, 最新攻击时间={}",
                totalBlacklistedIps, todayAttacks, latestAttackTime);

            return AjaxResult.success("获取成功", statistics);
        } catch (Exception e) {
            log.error("获取DDoS攻击统计信息失败: {}", e.getMessage());
            return AjaxResult.error("获取DDoS攻击统计信息失败");
        }
    }

    /**
     * 清理本地缓存
     * 可以通过定时任务或手动调用来清理过期的本地缓存数据
     *
     * @return 操作结果
     */
    @PostMapping("/clearLocalCache")
    public AjaxResult clearLocalCache() {
        try {
            int accessCountSize = ipAccessCountMap.size();
            int emailSentSize = emailSentMap.size();

            // 清空本地缓存
            ipAccessCountMap.clear();
            emailSentMap.clear();

            log.info("成功清理本地缓存，清理访问计数缓存: {}个，清理邮件发送记录: {}个", accessCountSize, emailSentSize);
            return AjaxResult.success("本地缓存清理成功",
                String.format("清理访问计数缓存: %d个，清理邮件发送记录: %d个", accessCountSize, emailSentSize));
        } catch (Exception e) {
            log.error("清理本地缓存失败: {}", e.getMessage());
            return AjaxResult.error("清理本地缓存失败");
        }
    }

    /**
     * 获取系统防护状态
     *
     * @return 系统防护状态
     */
    @GetMapping("/protectionStatus")
    public AjaxResult getProtectionStatus() {
        try {
            Boolean protectionStatus = redisCache.getCacheObject(SYSTEM_PROTECTION_KEY);
            boolean isProtectionEnabled = protectionStatus != null && protectionStatus;

            java.util.Map<String, Object> status = new java.util.HashMap<>();
            status.put("protectionEnabled", isProtectionEnabled);
            status.put("statusDescription", isProtectionEnabled ? "系统防护已启用" : "系统防护已关闭");
            status.put("queryTime", DateUtils.getDate());

            log.info("查询系统防护状态: {}", isProtectionEnabled);
            return AjaxResult.success("获取成功", status);
        } catch (Exception e) {
            log.error("获取系统防护状态失败: {}", e.getMessage());
            return AjaxResult.error("获取系统防护状态失败");
        }
    }

    /**
     * 关闭系统防护
     *
     * @return 操作结果
     */
    @PostMapping("/disableProtection")
    public AjaxResult disableProtection() {
        try {
            // 设置系统防护状态为false
            redisCache.setCacheObject(SYSTEM_PROTECTION_KEY, false);

            log.warn("【系统防护】管理员手动关闭系统防护");
            return AjaxResult.success("系统防护已关闭");
        } catch (Exception e) {
            log.error("关闭系统防护失败: {}", e.getMessage());
            return AjaxResult.error("关闭系统防护失败");
        }
    }

    /**
     * 启用系统防护
     *
     * @return 操作结果
     */
    @PostMapping("/enableProtection")
    public AjaxResult enableProtection() {
        try {
            // 设置系统防护状态为true
            redisCache.setCacheObject(SYSTEM_PROTECTION_KEY, true);

            log.warn("【系统防护】管理员手动启用系统防护");
            return AjaxResult.success("系统防护已启用");
        } catch (Exception e) {
            log.error("启用系统防护失败: {}", e.getMessage());
            return AjaxResult.error("启用系统防护失败");
        }
    }

    /**
     * 获取本地缓存统计信息
     *
     * @return 缓存统计信息
     */
    @GetMapping("/localCacheStats")
    public AjaxResult getLocalCacheStats() {
        try {
            int accessCountSize = ipAccessCountMap.size();
            int emailSentSize = emailSentMap.size();

            log.info("本地缓存统计 - 访问计数缓存: {}个，邮件发送记录: {}个", accessCountSize, emailSentSize);
            return AjaxResult.success("获取成功",
                String.format("访问计数缓存: %d个，邮件发送记录: %d个", accessCountSize, emailSentSize));
        } catch (Exception e) {
            log.error("获取本地缓存统计失败: {}", e.getMessage());
            return AjaxResult.error("获取本地缓存统计失败");
        }
    }
}
