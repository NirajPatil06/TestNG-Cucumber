package com.creatio.crm.application.stepDefinitions;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;

import com.creatio.crm.application.steps.CookiesPageSteps;
import com.creatio.crm.application.steps.HomePageSteps;
import com.creatio.crm.application.steps.LoginPageSteps;
import com.creatio.crm.application.steps.SignUpPageSteps;
import com.creatio.crm.framework.base.BasePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitions{	
	
	public CookiesPageSteps cookiesPage =null;
	public LoginPageSteps loginPage = null;
	public SignUpPageSteps signUpPage = null;
	public HomePageSteps homePage = null;
	
	@Given("Initialize all the page objects")
	public void initializePageObjects() {
		WebDriver driver = new BasePage().getDriver();
		cookiesPage = new CookiesPageSteps(driver);
		loginPage = new LoginPageSteps(driver);
		signUpPage = new SignUpPageSteps(driver);
		homePage = new HomePageSteps(driver);
	}

	@Given("Launch the application")
	public void launch_the_application() {
		loginPage.launchApplication();
	}

	@Then("Verify cookies popup is displayed successfully")
	public void verify_cookies_popup_is_displayed_successfully() {
		cookiesPage.verifyCookiesPopUpisDisplayed();
	}

	@Then("^Verify the cookies popup (.*)$")
	public void verifyCookiesPopUpContentData(String content) {
		cookiesPage.verifyCookiesPopUpContent(content);
	}

	@Then("Verify cookies popup logos are displayed successfully")
	public void verify_cookies_popup_logos_are_displayed_successfully() {
		cookiesPage.verifyCookiesPopUpLogos();
	}

	@Then("Verify cookies popup selection buttons are displayed successfully")
	public void verify_cookies_popup_selection_buttons_are_displayed_successfully() {
		cookiesPage.verifyCookiesPopUpSelectionButtons();
	}

	@Then("Verify cookies popup switch buttons are displayed successfully")
	public void verify_cookies_popup_switch_buttons_are_displayed_successfully() {
		cookiesPage.verifyCookiesPopUpSwitchButtons();
	}

	@When("User click on the show details link")
	public void user_click_on_the_show_details_link() {
		cookiesPage.clickOnShowDetailsLink();
	}

	@Then("Verify cookies popup should be displayed in expanded view")
	public void verify_cookies_popup_should_be_displayed_in_expanded_view() {
		cookiesPage.verifyCookiesPopUpExpandedView();
	}

	@When("User click on {string} button")
	public void user_click_on_button(String string) {
		cookiesPage.selectTheCookiesOption(string);
	}

	@Then("Cookies popup should be closed")
	public void cookies_popup_should_be_closed() {
		cookiesPage.verifyCookiesPopUpIsClosed();
	}

	@When("Click on login button")
	public void click_on_login_button() {
		loginPage.clickOnLoginButton();
	}

	@Then("Login should be successful")
	public void login_should_be_successful() {
		homePage.verifyLoginIsSuccessful();	
	}
	
	@When("User click on the signup link")
	public void user_click_on_the_signup_link() {
		loginPage.clickOnSignUpLink();
	}

	@Then("Signup page should be launched")
	public void signup_page_should_be_launched() {
		signUpPage.verifySignUpPageIsLaunched();
	}

	@When("Click on continue button")
	public void click_on_continue_button() {
		signUpPage.clickOnContinueButton();
	}

	@When("Enter company details")
	public void enter_company_details() throws SQLException {
		signUpPage.enterCompanyDetails();
	}

	@When("Click on signup button")
	public void click_on_signup_button() {
		signUpPage.clickOnSignUpButton();
	}

	@Then("Signup should be successful")
	public void signup_should_be_successful() {
		homePage.verifySignUpIsSuccessful();
	}
	
	@When("^I enter user data as (.*) and (.*)$")
	public void enterSignUpData(String user, String pass) {
		signUpPage.enterUserDetails(user, pass);
	}
	
	@When("^User enter (.*) and (.*)$")
	public void enterCredentials(String user, String pass) {
		loginPage.enterCredentials(user, pass);
	}

}
