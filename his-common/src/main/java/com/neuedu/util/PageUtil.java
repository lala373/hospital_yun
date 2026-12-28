package com.neuedu.util;
//分页参数的类型转换器
import java.util.Map;

public class PageUtil {
    //    将我们的分页提交map请求中，将nowPage和pageSize这两个参数转换成Integer类型
    public static Map<String,Object> objectToInt(Map<String,Object> map) {
        map.put("nowPageNumber", new Integer(map.get("nowPageNumber").toString()));
        map.put("pageSize", new Integer(map.get("pageSize").toString()));
        return map;
    }
}