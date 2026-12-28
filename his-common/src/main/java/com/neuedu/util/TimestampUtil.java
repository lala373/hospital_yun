package com.neuedu.util;
// 批量格式化时间‘2026-11-27 14：46’
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;

public class TimestampUtil {
    public static void formatTimestamp(List<Map<String,Object>> list,String name) {
        SimpleDateFormat smf = new SimpleDateFormat("YYYY-MM-dd hh:mm:ss");
        for(Map<String,Object> m : list) {
            Object ct = m.get(name);
            if(ct!=null) {
                Timestamp date = (Timestamp)ct;
                String s = smf.format(date);
                m.put(name, s);
            }
        }
    }
}