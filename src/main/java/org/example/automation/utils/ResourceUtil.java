package org.example.automation.utils;

import java.io.InputStream;

public final class ResourceUtil {

    private ResourceUtil() {}

    public static InputStream getAsStream(String path) {
        InputStream inputStream = ResourceUtil.class
                .getClassLoader()
                .getResourceAsStream(path);

        if (inputStream == null) {
            throw new IllegalArgumentException(
                    "Resource not found %s".formatted(path));
        }

        return inputStream;
    }
}
