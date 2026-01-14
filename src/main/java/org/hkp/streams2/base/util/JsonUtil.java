package org.hkp.streams2.base.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

public class JsonUtil {
    // 初始化一次ObjectMapper（线程安全，避免重复创建消耗资源）
    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper()
            .registerModule(new JavaTimeModule()) // 支持Java 8 LocalDate/LocalDateTime
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS) // 日期序列化为字符串（而非时间戳）
            .disable(SerializationFeature.FAIL_ON_EMPTY_BEANS)
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false) // 忽略未知字段
            .configure(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT, true); // 空字符串视为null

    // 私有构造器：禁止实例化
    private void JsonUtils() {}

    /**
     * JSON字符串反序列化为Java对象
     * @param json JSON字符串
     * @param clazz 目标对象类型
     * @return 目标对象
     * @throws JsonProcessingException 反序列化异常
     */
    public static <T> T fromJson(String json, Class<T> clazz) throws JsonProcessingException {
        if (json == null || json.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON string cannot be empty!");
        }
        return OBJECT_MAPPER.readValue(json, clazz);
    }

    /**
     * Java对象序列化为JSON字符串
     * @param obj 待序列化对象
     * @return JSON字符串
     * @throws JsonProcessingException 序列化异常
     */
    public static String toJson(Object obj) throws JsonProcessingException {
        if (obj == null) {
            throw new IllegalArgumentException("Object cannot be null!");
        }
        return OBJECT_MAPPER.writeValueAsString(obj);
    }
}
