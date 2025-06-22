package com.fisco.traces.utils;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

public class TimeUtils {
    public static String getCurrentTime(Long providedTimestamp) {
        Instant instant = Instant.ofEpochMilli(providedTimestamp);
        return instant.atZone(ZoneId.of("Asia/Shanghai")).toLocalDate()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }
}
