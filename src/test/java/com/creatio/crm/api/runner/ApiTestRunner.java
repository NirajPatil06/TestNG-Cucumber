package com.creatio.crm.api.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;


@CucumberOptions(
        features = "ApiFeatures",
        glue = {"com.creatio.crm.api.stepDefinitions"},
        plugin = {"pretty", "html:Reports/cucumber-api-testResults-report.html"}
)

public class ApiTestRunner extends AbstractTestNGCucumberTests {

    @Test
    public void runCucumberTests() {
        // This method is intentionally left empty. The test runner will be executed by TestNG.
    }

}
