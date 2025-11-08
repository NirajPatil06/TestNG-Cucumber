#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
Feature: Creatio SignUp Feature
  I want to use this feature file to validate all the scenarios related to SignUp Feature

  Background: Initialize all the pages
    Given Initialize all the page objects

  @Regression
  Scenario: Verify SignUp is displayed
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    When User click on "AllowAll" button
    Then Cookies popup should be closed
    When User click on the signup link
    Then Signup page should be launched

  @SignUp @Failed
  Scenario Outline: Verify SignUp feature to create new account
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    When User click on "AllowAll" button
    Then Cookies popup should be closed
    When User click on the signup link
    Then Signup page should be launched
    When I enter user data as <Username> and <password>
    And Click on continue button
    And Enter company details
    And Click on signup button
    Then Signup should be successful

    Examples: 
      | Username                     | password               |
      | BharathTechAcademy@gmail.com | BharathTechAcademy@123 |
