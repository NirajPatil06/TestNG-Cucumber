package com.creatio.crm.application.steps;

import org.testng.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.creatio.crm.application.elements.CookiesPageElements;

public class CookiesPageSteps extends CookiesPageElements{
	
	public CookiesPageSteps(WebDriver driver){
		PageFactory.initElements(driver, this);
	}
	
	public void verifyCookiesPopUpisDisplayed() {		
		waitForElement(cookiesHeader, 30);
	}
	
	public void verifyCookiesPopUpContent(String expContent) {
		String actualContent = getElementText(cookiesContent);
		Assert.assertEquals(actualContent.trim(), expContent.trim());
	}
	
	public void verifyCookiesPopUpLogos() {
		Assert.assertTrue(isElementDisplayed(creatioLogo));
		Assert.assertTrue(isElementDisplayed(cookiebotLogo));
	}
	
	public void verifyCookiesPopUpSelectionButtons() {
		Assert.assertTrue(isElementDisplayed(allowAllBtn));
		Assert.assertTrue(isElementDisplayed(allowSelectionBtn));
		Assert.assertTrue(isElementDisplayed(denyBtn));
	}
	
	public void verifyCookiesPopUpSwitchButtons() {
		Assert.assertTrue(!isElementEnabled(necessarySwitchtn));
		Assert.assertTrue(isElementEnabled(preferencesSwitchBtn));
		Assert.assertTrue(isElementEnabled(statisticsSwitchBtn));
		Assert.assertTrue(isElementEnabled(marketingSwitchBtn));
	}
	
	public void verifyCookiesPopUpNecessarySwitchButtonIsDisabled() {
		Assert.assertTrue(!isElementEnabled(necessarySwitchtn));
	}
	
	public void selectTheCookiesOption(String option) {
		if(option.equalsIgnoreCase("AllowAll")) {
			click(allowAllBtn);
		}else if(option.equalsIgnoreCase("AllowSelection")) {
			click(allowSelectionBtn);
		}else if(option.equalsIgnoreCase("Deny")) {
			click(denyBtn);
		}
	}

	public void verifyCookiesPopUpIsClosed() {
		waitForElementDisappeared(cookiesHeader, 30);
	}

	public void clickOnShowDetailsLink() {
		click(showDetailsLink);
	}

	public void verifyCookiesPopUpExpandedView() {
		waitForElement(cookiePopUpExpandedDetails, 10);
	}
}
