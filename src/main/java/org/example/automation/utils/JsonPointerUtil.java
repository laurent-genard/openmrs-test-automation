package org.example.automation.utils;

import java.util.List;
import java.util.regex.Pattern;

public final class JsonPointerUtil {

    private static final Pattern SLASH_PATTERN = Pattern.compile("/");
    private static final Pattern UNESCAPE_PATTERN = Pattern.compile("~[01]");

    private JsonPointerUtil() {}

    public static List<String> parsePointer(String pointer) {
        if (pointer.isBlank() || !pointer.startsWith("/")) {
            throw new IllegalArgumentException("Invalid JSON pointer: " + pointer);
        }

        return SLASH_PATTERN.splitAsStream(pointer.substring(1))
                .map(JsonPointerUtil::unescapeToken)
                .toList();
    }

    private static String unescapeToken(String token) {
        if (!token.contains("~")) {
            return token;
        }
        return UNESCAPE_PATTERN.matcher(token).replaceAll(match ->
                "~1".equals(match.group()) ? "/" : "~");
    }
}
