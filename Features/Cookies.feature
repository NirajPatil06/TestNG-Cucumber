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
Feature: Creatio Cookies Feature
  I want to use this feature file to validate all the scenarios related to Cookies Feature

  Background: Initialize all the pages
    Given Initialize all the page objects

  @Sanity
  Scenario: Verify Cookies popup is displayed
    Given Launch the application
    Then Verify cookies popup is displayed successfully

  @Sanity @Regression @Failed
  Scenario Outline: Verify Cookies popup content
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    And Verify the cookies popup <Content>

    Examples: 
      | Content                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
      | We may use cookies and similar technologies to collect information about the ways you interact with and use the website, to support and enhance features and functionality, to monitor performance, to personalize content and experiences, for marketing and analytics, and for other lawful purposes. We also may share information about your use of our site with our social media, advertising and analytics partners who may combine it with other information that you’ve provided to them or that they’ve collected from your use of their services. Please, see more details on the "About" tab |

  @Sanity
  Scenario: Verify Cookies popup Logos
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    And Verify cookies popup logos are displayed successfully

  @Sanity
  Scenario: Verify Cookies popup Selection buttons
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    And Verify cookies popup selection buttons are displayed successfully

  @Regression
  Scenario: Verify Cookies popup switch buttons
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    And Verify cookies popup switch buttons are displayed successfully

  @Regression @Smoke
  Scenario: Verify Cookies popup expanded view
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    When User click on the show details link
    Then Verify cookies popup should be displayed in expanded view

  @Regression @Smoke
  Scenario: Verify Accept all Cookies feature
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    When User click on "AllowAll" button
    Then Cookies popup should be closed

  @Regression @Smoke
  Scenario: Verify Deny all Cookies feature
    Given Launch the application
    Then Verify cookies popup is displayed successfully
    When User click on "Deny" button
    Then Cookies popup should be closed
