package org.example.automation.utils;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.JsonNodeFactory;

import java.util.Locale;

public final class JsonValueFactory {

    private JsonValueFactory() {
    }

    public static JsonNode createValue(JsonNodeFactory factory, String value, String valueType) {
        if (valueType.isBlank()) {
            throw new IllegalArgumentException("Value type is required when setting a JSON value");
        }

        return switch (valueType.trim().toLowerCase(Locale.ROOT)) {
            case "string" -> factory.stringNode(value);
            case "integer" -> factory.numberNode(parseInteger(value));
            case "boolean" -> factory.booleanNode(parseBoolean(value));
            default -> throw new IllegalArgumentException("Unsupported JSON value type: " + valueType);
        };
    }

    private static int parseInteger(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid integer value: " + value, e);
        }
    }

    private static boolean parseBoolean(String value) {
        if ("true".equalsIgnoreCase(value)) return true;
        if ("false".equalsIgnoreCase(value)) return false;
        throw new IllegalArgumentException("Invalid boolean value: " + value);
    }
}
