package com.creatio.crm.api.stepDefinitions;

import com.creatio.crm.api.pages.ApiPage;
import com.creatio.crm.framework.api.commons.ApiCommons;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ApiStepDefinitions extends ApiCommons {

    String repoName;

    @Given("the user sets the repository name as {string}")
    public void theUserSetsTheRepositoryNameAs(String name) {
        this.repoName=name;
    }

    @When("User sends {string} request to {string} to create the repository with visibility {string}")
    public void userSendsRequestToToCreateTheRepositoryWithVisibility(String requestType, String endPoint, String visibility) {
        getResponse(requestType, endPoint, ApiPage.createRepoRequestBody(repoName, Boolean.parseBoolean(visibility)));
    }

    @Then("User should get the response code as {int}")
    public void userShouldGetTheResponseCodeAs(int expectedStatusCode) {
        verifyStatusCode(expectedStatusCode);
    }

    @And("User should get the response message as {string}")
    public void userShouldGetTheResponseMessageAs(String expectedStatusMessage) {
        verifyStatusMessage(expectedStatusMessage);
    }

    @And("the response time should be less than {int} seconds")
    public void theResponseTimeShouldBeLessThanSeconds(int expectedResponseTime) {
        verifyResponseTime(expectedResponseTime);
    }

    @And("the response body should have {string} as {string}")
    public void theResponseBodyShouldHaveAs(String key, String value) {
        verifyResponseBody(key, value);
    }

    @When("User sends {string} request to {string} to get the repository")
    public void userSendsRequestToToGetTheRepository(String requestType, String endPoint) {
        getResponse(requestType, endPoint, null);
    }

    @When("User sends {string} request to {string} to update the repository with visibility {string}")
    public void userSendsRequestToToUpdateTheRepositoryWithVisibility(String requestType, String endPoint, String visibility) {
        getResponse(requestType, endPoint, ApiPage.updateRepoRequestBody( Boolean.parseBoolean(visibility)));
    }

    @When("User sends {string} request to {string} to delete the repository")
    public void userSendsRequestToToDeleteTheRepository(String requestType, String endPoint) {
        getResponse(requestType, endPoint, null);
    }

}
