package com.storemanager.test.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Map;

import static org.junit.Assert.assertNotNull;

public class TestUtil {

    private static final TypeReference<Map<String, String>> MAP_TYPE_REF = new TypeReference<>() {
    };
    private static ObjectMapper objectMapper = new ObjectMapper();

    public static String extractToken(String body) throws JsonProcessingException {
        Map<String, String> map = stringToMap(body);
        return map.get("token");
    }

    public static Map<String, String> stringToMap(String body) throws JsonProcessingException {
        return objectMapper.readValue(body, MAP_TYPE_REF);
    }

}
