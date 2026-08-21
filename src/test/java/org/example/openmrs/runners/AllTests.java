package org.example.openmrs.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

@CucumberOptions(
        features = "classpath:features/",
        glue = {
                "org.example.openmrs"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/all-tests.html",
                "json:target/cucumber-reports/all-tests.json"})
public class AllTests extends AbstractTestNGCucumberTests {
    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
