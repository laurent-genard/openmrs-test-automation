package org.example.openmrs.models;

import lombok.Builder;

import java.util.List;

@Builder(toBuilder = true)
public record PatientData(
        PersonData person,
        List<Identifier> identifiers) {}
