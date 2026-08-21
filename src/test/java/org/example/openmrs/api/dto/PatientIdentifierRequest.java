package org.example.openmrs.api.dto;

import lombok.Builder;

@Builder(toBuilder = true)
public record PatientIdentifierRequest(
        String identifier,
        String identifierType,
        boolean preferred) {}
