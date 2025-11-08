package com.creatio.crm.application.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.Test;

@CucumberOptions(
		features="Features",
		glue={"com.creatio.crm.application.stepDefinitions","com.creatio.crm.framework.base"},
		plugin= {"pretty","html:Reports/AutomationTestResults.html"}
		,tags="@Failed"
		)

public class E2ETestRunner  extends AbstractTestNGCucumberTests {

	@Test
	public void runCucumberTests(){

	}

}
