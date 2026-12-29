package com.neuedu.util;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

/**
 * 时间字段格式化工具
 */
public class TimestampUtil {
    public static void formatTimestamp(List<Map<String, Object>> list, String name) {
        if (list == null) {
            return;
        }
        SimpleDateFormat smf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        for (Map<String, Object> m : list) {
            Object ct = m.get(name);
            if (ct instanceof Timestamp) {
                m.put(name, smf.format((Timestamp) ct));
            }
        }
    }
}