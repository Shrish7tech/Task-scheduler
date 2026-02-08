package com.rbih.taskscheduler.testutils;

import java.lang.reflect.Field;

public class TestUtils {
    private TestUtils() {
        // utility class+

    }

    public static void setField(Object target, String fieldName, Object value) {
        try {
            Field field = target.getClass().getDeclaredField(fieldName);
            field.setAccessible(true);
            field.set(target, value);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
