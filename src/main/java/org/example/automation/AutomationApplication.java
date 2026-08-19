package org.example.automation;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication(scanBasePackages = {
        "org.example.automation",
        "org.example.openmrs"})
@ConfigurationPropertiesScan(basePackages = {
        "org.example.automation",
        "org.example.openmrs"})
public class AutomationApplication {}
