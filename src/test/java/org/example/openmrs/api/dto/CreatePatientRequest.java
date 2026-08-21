package org.example.openmrs.api.dto;

import lombok.Builder;

import java.util.List;

@Builder(toBuilder = true)
public record CreatePatientRequest(
        List<PatientIdentifierRequest> identifiers,
        PersonRequest person) {}
