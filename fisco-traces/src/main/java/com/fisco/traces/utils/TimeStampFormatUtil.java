package com.fisco.traces.utils;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * 时间戳格式化工具类
 * 支持将System.currentTimeMillis()返回的毫秒时间戳格式化为多种常见格式
 */
public class TimeStampFormatUtil {

    // 常见时间格式定义（键为格式标识，值为格式字符串）
    public static final Map<String, String> COMMON_FORMATS = new HashMap<>();

    static {
        // 日期格式
        COMMON_FORMATS.put("yyyy-MM-dd", "yyyy-MM-dd");
        COMMON_FORMATS.put("yyyy/MM/dd", "yyyy/MM/dd");
        COMMON_FORMATS.put("yyyy年MM月dd日", "yyyy年MM月dd日");

        // 日期时间格式
        COMMON_FORMATS.put("yyyy-MM-dd HH:mm:ss", "yyyy-MM-dd HH:mm:ss");
        COMMON_FORMATS.put("yyyy-MM-dd HH:mm", "yyyy-MM-dd HH:mm");
        COMMON_FORMATS.put("yyyy/MM/dd HH:mm:ss", "yyyy/MM/dd HH:mm:ss");

        // 时间格式
        COMMON_FORMATS.put("HH:mm:ss", "HH:mm:ss");
        COMMON_FORMATS.put("HH:mm", "HH:mm");

        // 完整格式（含毫秒）
        COMMON_FORMATS.put("yyyy-MM-dd HH:mm:ss.SSS", "yyyy-MM-dd HH:mm:ss.SSS");
    }

    /**
     * 将毫秒时间戳格式化为指定格式的字符串
     * @param timestamp 毫秒时间戳（如System.currentTimeMillis()）
     * @param format 时间格式字符串（如"yyyy-MM-dd HH:mm:ss"）
     * @return 格式化后的时间字符串
     */
    public static String format(long timestamp, String format) {
        if (format == null || format.trim().isEmpty()) {
            throw new IllegalArgumentException("时间格式不能为空");
        }

        // 将毫秒时间戳转换为LocalDateTime
        LocalDateTime dateTime = LocalDateTime.ofInstant(
                Instant.ofEpochMilli(timestamp),
                ZoneId.systemDefault()
        );

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            return dateTime.format(formatter);
        } catch (Exception e) {
            throw new IllegalArgumentException("时间格式错误：" + format, e);
        }
    }

    /**
     * 将毫秒时间戳格式化为常见格式
     * @param timestamp 毫秒时间戳
     * @param formatKey 常见格式的标识（如"yyyy-MM-dd"）
     * @return 格式化后的时间字符串
     */
    public static String formatCommon(long timestamp, String formatKey) {
        if (!COMMON_FORMATS.containsKey(formatKey)) {
            throw new IllegalArgumentException("不支持的常见格式标识：" + formatKey);
        }
        return format(timestamp, COMMON_FORMATS.get(formatKey));
    }

    /**
     * 获取当前时间戳的所有常见格式
     * @param timestamp 毫秒时间戳
     * @return 包含所有常见格式的Map（键为格式标识，值为格式化结果）
     */
    public static Map<String, String> formatAllCommon(long timestamp) {
        Map<String, String> result = new HashMap<>();
        for (Map.Entry<String, String> entry : COMMON_FORMATS.entrySet()) {
            result.put(entry.getKey(), format(timestamp, entry.getValue()));
        }
        return result;
    }

}