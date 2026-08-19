package org.example.openmrs.config;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import java.net.URI;

@Validated
@ConfigurationProperties(prefix = "api")
public record ApiProperties(
        @NotNull URI baseUrl,
        @NotBlank String username,
        @NotBlank String password) {}
