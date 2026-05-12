package edu.wtbu.helper;

import com.alibaba.fastjson.JSON;

public class JsonUtil {
    private JsonUtil() {
    }

    public static String toJson(Object obj) {
        return JSON.toJSONString(obj);
    }
}
