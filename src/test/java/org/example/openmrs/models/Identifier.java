package org.example.openmrs.models;

import org.jspecify.annotations.Nullable;

public record Identifier(
        @Nullable IdentifierType identifierType,
        @Nullable Boolean generate) {}
