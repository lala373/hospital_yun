package com.neuedu.util;

/**
 * 参数容错转换工具
 */
public class ParamUtil {
    /**
     * 能转换为整数则转换，否则返回默认值
     */
    public static String stringToInt(String str, int def) {
        if (str == null || str.trim().length() == 0) {
            str = def + "";
        } else {
            try {
                Integer.parseInt(str);
            } catch (Exception e) {
                str = def + "";
            }
        }
        return str;
    }

    public static Integer strToInt(String str, int def) {
        return Integer.parseInt(stringToInt(str, def));
    }
}