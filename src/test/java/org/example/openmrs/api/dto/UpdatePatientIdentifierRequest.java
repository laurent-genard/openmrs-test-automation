package org.example.openmrs.api.dto;

import lombok.Builder;

@Builder(toBuilder = true)
public record UpdatePatientIdentifierRequest(
        String identifier) {}
