package com.digitalmoney.apitransactions.pkg.Utils;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.lang.RandomStringUtils;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.Map;
import java.util.regex.Pattern;

public class Utils {

    public static ObjectMapper objectMapper() {
        ObjectMapper objectMapper = new ObjectMapper();
        objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
        return objectMapper;
    }

    public static String toJSON(Object obj) throws JsonProcessingException {
        return objectMapper().writeValueAsString(obj);
    }

    public static <T> T fromJSON(String json, Class<T> type) throws JsonProcessingException {
        return objectMapper().readValue(json, type);
    }

    public static Map<String, Object> classToMap(Object obj) {
        Map map = objectMapper().convertValue(obj, Map.class);
        return map;
    }

    public static <T> T fromStringTo(String value, Class<T> type) {
        Object conversion = "";
        if (type == Integer.class) {
            conversion = Integer.parseInt(value);
        } else if (type == Float.class) {
            conversion = Float.parseFloat(value);
        } else if (type == Double.class) {
            conversion = Double.parseDouble(value);
        } else if (type == Boolean.class) {
            conversion = Boolean.parseBoolean(value);
        } else if (type == String.class) {
            conversion = value;
        } else {
            return type.cast(conversion);
        }
        return type.cast(conversion);
    }

    public static Boolean patternMatches(String str, String regexPattern) {
        return Pattern
                .compile(regexPattern)
                .matcher(str)
                .matches();
    }

    public static Boolean patternFind(String str, String regexPattern) {
        return Pattern
                .compile(regexPattern)
                .matcher(str)
                .find();
    }

    public static Boolean emailValidation(String email) {
        String regexPattern = "^(.+)@(\\S+)$";
        return patternMatches(email, regexPattern);
    }

    public static Boolean notStrangeChars(String str) {
        String regexPattern = "[!@#$%&*()_+=|<>?{}\\[\\]~-]";
        return !patternMatches(str, regexPattern);
    }

    public static Boolean digitsAndLetters(String str) {
        String regexPattern = "[^A-Za-z0-9]";
        return !patternFind(str, regexPattern);
    }

    public static Boolean digitsValidation(String str) {
        String regexPattern = "[^0-9]";
        return !patternFind(str, regexPattern);
    }

    public static Boolean passwordValidation(String password) {
        String regexPattern1 = "[!@#$%&*()_+=|<>?{}\\[\\]~-]";
        String regexPattern2 = "[^0-9]";
        String regexPattern3 = "[^A-Za-z]";
        return patternFind(password, regexPattern1) && patternFind(password, regexPattern2) && patternFind(password, regexPattern3);
    }

    public static Boolean phoneValidation(String phone) {
        String regexPattern = "^[+][0-9]{1,3}[-][[(]{0,1}[0-9]+[-)\\s]{0,1}]*[0-9]{4}$";
        return patternMatches(phone, regexPattern);
    }

    public static String randomString() {
        return RandomStringUtils.randomAlphanumeric(10).toUpperCase();
    }

}

