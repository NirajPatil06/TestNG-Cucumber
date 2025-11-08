package com.creatio.crm.framework.base;

import java.io.File;
import java.io.IOException;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.creatio.crm.framework.utilies.PropUtil;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.testng.Assert;

public class BasePage{
	
	// This class will have all the common methods related to browser configurations to initialize the test scripts
	
	private static WebDriver driver = null;
	public Properties prop = PropUtil.readData("Config.properties");
	
	//Method to launch the browser based on the browser name coming from runner file
	@Before
	public void setupBrowser() {
		String browserName = prop.getProperty("browser");
		if(browserName.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}else if(browserName.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		}else if(browserName.equalsIgnoreCase("Edge")) {
			driver = new EdgeDriver();
		}else {
			Assert.fail("Invalid Browser Name");
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
	}
	
	//Method to tear-down/close the browser windows	
	@After(order=0)
	public void tearDownBrowser() {
		driver.quit();
	}
	
	// Method to share browser session (driver) details with all other classes
	public WebDriver getDriver() {
		return driver;
	}
	
	// Method to modify browser session (driver) details from all other classes
	public void setDriver(WebDriver newDriver) {
		driver = newDriver;
	}
	
	// method to tear down the browser sessions
	@After(order=1)
	public void failedTestListener(Scenario scenario) throws IOException {
		if (scenario.isFailed()) {
			File file = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			byte[] fileContent = FileUtils.readFileToByteArray(file);
			scenario.attach(fileContent, "image/png", "Screenshot");
		}
	}
}
