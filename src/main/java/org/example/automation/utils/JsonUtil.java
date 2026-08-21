package org.example.automation.utils;

import org.example.automation.models.JsonOverride;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
import tools.jackson.databind.node.JsonNodeFactory;
import tools.jackson.databind.node.ObjectNode;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.List;

public final class JsonUtil {

    private static final JsonNodeFactory NODE_FACTORY = JsonNodeFactory.instance;

    private JsonUtil() {}

    public static ObjectNode load(
            JsonMapper jsonMapper,
            String path
    ) {
        try (InputStream inputStream = ResourceUtil.getAsStream(path)) {
            JsonNode jsonNode = jsonMapper.readTree(inputStream);

            if (!(jsonNode instanceof ObjectNode objectNode)) {
                throw new IllegalArgumentException(
                        "JSON resource must contain a JSON object: %s".formatted(path));
            }

            return objectNode;
        } catch (IOException e) {
            throw new UncheckedIOException(
                    "Failed to read resource: %s".formatted(path), e);
        }
    }

    public static void applyOverrides(JsonNode root, List<JsonOverride> overrides) {
        overrides.forEach(override -> applyOverride(root, override));
    }

    private static void applyOverride(JsonNode root, JsonOverride override) {
        List<String> tokens = JsonPointerUtil.parsePointer(override.jsonPointer());

        ObjectNode parent = findOrCreateParent(root, tokens);
        String target = tokens.getLast();

        if (Boolean.TRUE.equals(override.missing())) {
            parent.remove(target);
        } else {
            JsonNode newValue = JsonValueFactory.createValue(
                    NODE_FACTORY,
                    override.value(),
                    override.valueType()
            );
            parent.set(target, newValue);
        }
    }

    private static ObjectNode findOrCreateParent(JsonNode root, List<String> tokens) {
        if (tokens.isEmpty()) {
            throw new IllegalArgumentException("JSON pointer must target a property");
        }

        if (!(root instanceof ObjectNode current)) {
            throw new IllegalArgumentException("Root node must be an ObjectNode");
        }

        for (int i = 0; i < tokens.size() - 1; i++) {
            current = findOrCreateChild(current, tokens.get(i));
        }

        return current;
    }

    private static ObjectNode findOrCreateChild(ObjectNode parent, String token) {
        JsonNode child = parent.get(token);

        if (child == null || child.isNull()) {
            ObjectNode newObject = NODE_FACTORY.objectNode();
            parent.set(token, newObject);
            return newObject;
        }

        if (child instanceof ObjectNode objectNode) {
            return objectNode;
        }

        throw new IllegalArgumentException("Cannot traverse non-object JSON node at: " + token);
    }
}
