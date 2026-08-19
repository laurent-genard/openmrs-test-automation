package org.example.openmrs.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "classpath:features/api/",
        glue = {
                "org.example.openmrs.config",
                "org.example.openmrs.steps.api",
                "org.example.openmrs.hooks.api"},
        tags = "",
        plugin = {"pretty", "html:target/cucumber-api-report.html"})
public class ApiTest extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
