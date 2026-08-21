package org.example.openmrs.api.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;

import java.time.OffsetDateTime;
import java.util.List;

@Builder(toBuilder = true)
public record PersonRequest(
        String gender,
        @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSZ") OffsetDateTime birthdate,
        boolean birthdateEstimated,
        boolean dead,
        List<PersonNameRequest> names) {}
