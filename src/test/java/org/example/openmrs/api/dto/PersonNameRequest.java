package org.example.openmrs.api.dto;

import lombok.Builder;

@Builder(toBuilder = true)
public record PersonNameRequest(
        String givenName,
        String middleName,
        String familyName) {}
