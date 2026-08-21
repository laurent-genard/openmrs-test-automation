package org.example.automation.utils;

import java.util.Locale;

public final class EnumUtil {

    private EnumUtil() {}

    public static <T extends Enum<T>> T fromString(Class<T> enumClass, String value) {
        return Enum.valueOf(enumClass, value.toUpperCase(Locale.ROOT));
    }
}
