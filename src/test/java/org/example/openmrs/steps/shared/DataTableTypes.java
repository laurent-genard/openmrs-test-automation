package org.example.openmrs.steps.shared;

import io.cucumber.java.DataTableType;
import org.example.automation.models.JsonOverride;
import org.jspecify.annotations.Nullable;

import java.util.Map;

public class DataTableTypes {

    @DataTableType
    public JsonOverride jsonOverride(Map<String, String> row) {
        return new JsonOverride(
                required(row, "json pointer"),
                nullableBoolean(row.get("missing")),
                row.get("value"),
                row.get("value type"));
    }

    private String required(
            Map<String, String> row,
            String column
    ) {
        String value = row.get(column);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                    "DataTable column '%s' is required".formatted(column));
        }

        return value;
    }

    private @Nullable Boolean nullableBoolean(
            @Nullable String value
    ) {
        return value == null || value.isBlank() ? null : Boolean.valueOf(value);
    }
}
