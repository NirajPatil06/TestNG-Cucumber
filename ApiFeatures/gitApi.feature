Feature: As part of this feature , we are validating Git repository related API's

  Scenario: Create a repository for the authenticated user
    Given  the user sets the repository name as "SampleRepoFromRestAssured"
    When User sends "POST" request to "/user/repos" to create the repository with visibility "true"
    Then User should get the response code as 201
    And User should get the response message as "Created"
    And the response time should be less than 2 seconds
    And the response body should have "name" as "SampleRepoFromRestAssured"
    And the response body should have "private" as "true"

  Scenario: Get a repository for the authenticated user
    When User sends "GET" request to "/repos/bharathtechacademy5/SampleRepoFromRestAssured" to get the repository
    Then User should get the response code as 200
    And User should get the response message as "OK"
    And the response time should be less than 2 seconds
    And the response body should have "name" as "SampleRepoFromRestAssured"
    And the response body should have "private" as "true"

  Scenario: Update a repository for the authenticated user
    When User sends "PATCH" request to "/repos/bharathtechacademy5/SampleRepoFromRestAssured" to update the repository with visibility "false"
    Then User should get the response code as 200
    And User should get the response message as "OK"
    And the response time should be less than 2 seconds
    And the response body should have "name" as "SampleRepoFromRestAssured"
    And the response body should have "private" as "false"

  Scenario: Delete a repository for the authenticated user
    When User sends "DELETE" request to "/repos/bharathtechacademy5/SampleRepoFromRestAssured" to delete the repository
    Then User should get the response code as 204
    And User should get the response message as "No Content"
    And the response time should be less than 2 seconds
