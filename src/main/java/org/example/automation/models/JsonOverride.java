package org.example.automation.models;

import org.jspecify.annotations.Nullable;

public record JsonOverride(
        String jsonPointer,
        @Nullable Boolean missing,
        @Nullable String value,
        @Nullable String valueType) {}
