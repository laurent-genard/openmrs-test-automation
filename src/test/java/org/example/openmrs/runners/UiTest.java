package org.example.openmrs.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "classpath:features/ui/",
        glue = {
                "org.example.openmrs.config",
                "org.example.openmrs.steps.ui",
                "org.example.openmrs.hooks.ui"},
        tags = "",
        plugin = {"pretty", "html:target/cucumber-ui-report.html"})
public class UiTest extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
