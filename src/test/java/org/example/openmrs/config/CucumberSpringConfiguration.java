package org.example.openmrs.config;

import io.cucumber.spring.CucumberContextConfiguration;
import org.example.automation.AutomationApplication;
import org.springframework.boot.test.context.SpringBootTest;

@CucumberContextConfiguration
@SpringBootTest(classes = AutomationApplication.class)
public class CucumberSpringConfiguration {}
