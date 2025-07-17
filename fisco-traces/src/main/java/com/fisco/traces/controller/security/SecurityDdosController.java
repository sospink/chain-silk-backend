package com.fisco.traces.controller.security;

import com.fisco.common.core.controller.BaseController;
import com.fisco.common.core.domain.AjaxResult;
import com.fisco.common.core.redis.RedisCache;
import com.fisco.common.utils.DateUtils;
import com.fisco.common.utils.ip.IpUtils;
import com.fisco.traces.domain.IPInfo;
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
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

@RestController
@RequestMapping("/security")
public class SecurityDdosController extends BaseController {
    private static final Logger log = LoggerFactory.getLogger(SecurityDdosController.class);

    // 访问频率限制：每分钟最多允许30次访问
    private static final int RATE_LIMIT_PER_MINUTE = 30;
    // IP黑名单过期时间（分钟）
    private static final int BLACKLIST_EXPIRE_MINUTES = 30;
    // 触发黑名单的访问次数阈值
    private static final int BLACKLIST_THRESHOLD = 100;
    // IP地址正则表达式
    private static final Pattern IP_PATTERN = Pattern.compile(
        "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$");

    @Autowired
    private RedisCache redisCache;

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
            
            // 处理旧数据格式
            if (blacklistObj instanceof Boolean && (Boolean) blacklistObj) {
                // 如果是旧的Boolean类型且为true，则转换为新格式
                redisCache.setCacheObject(blacklistKey, ipInfo, BLACKLIST_EXPIRE_MINUTES, TimeUnit.MINUTES);
                log.warn("检测到黑名单IP的访问尝试: {}", ipInfo.getIp());
                return AjaxResult.error("您的IP已被临时封禁，请稍后再试");
            } else if (blacklistObj instanceof IPInfo) {
                // 如果是新的IPInfo类型
                log.warn("检测到黑名单IP的访问尝试: {}", ipInfo.getIp());
                return AjaxResult.error("您的IP已被临时封禁，请稍后再试");
            }

            // 访问频率计数
            String rateKey = "rate:" + ipAddress;
            String countKey = "count:" + ipAddress;
            
            // 增加访问计数
            Long count = redisCache.getCacheObject(rateKey);
            if (count == null) {
                count = 1L;
                redisCache.setCacheObject(rateKey, count, 1, TimeUnit.MINUTES);
            } else {
                count++;
                redisCache.setCacheObject(rateKey, count, 1, TimeUnit.MINUTES);
            }

            // 增加总访问计数
            Long totalCount = redisCache.getCacheObject(countKey);
            if (totalCount == null) {
                totalCount = 1L;
                redisCache.setCacheObject(countKey, totalCount, 5, TimeUnit.MINUTES);
            } else {
                totalCount++;
                redisCache.setCacheObject(countKey, totalCount, 5, TimeUnit.MINUTES);
            }

            // 检查是否超过频率限制
            if (count > RATE_LIMIT_PER_MINUTE) {
                log.warn("检测到频繁访问: IP={}, 访问次数={}/分钟", ipInfo.getIp(), count);
                
                // 检查是否需要加入黑名单
                if (totalCount > BLACKLIST_THRESHOLD) {
                    log.error("IP: {} 已被加入黑名单，访问次数过多: {}", ipInfo.getIp(), totalCount);
                    redisCache.setCacheObject(blacklistKey, ipInfo, BLACKLIST_EXPIRE_MINUTES, TimeUnit.MINUTES);
                    return AjaxResult.error("检测到异常访问，您的IP已被临时封禁");
                }
                
                return AjaxResult.error("访问过于频繁，请稍后再试");
            }

            // 正常访问记录
            log.info("正常访问: IP={}, 当前访问次数={}/分钟", ipInfo.getIp(), count);
            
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
            redisCache.deleteObject("count:" + ip);
            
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
}
