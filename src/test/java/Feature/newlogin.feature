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
@tag
Feature: To Launch the Browser
  

  @TC-01
  Scenario: To Test Fashion App
    When User is Launching Fashion App
    And User is Navigating to URL "http://www.automationpractice.pl/index.php"
    And User is Entering Username "ragavthiyagu@gmail.com"
    And User is Entering Password "Tveera7@7"
    Then Usr is Logged in Validating Home Page
    
    
  @TC-02
  Scenario Outline: To Test Multiple Username and Password as a Negative Scenario
    When User is Launching Fashion App
    And User is Navigating to URL "http://www.automationpractice.pl/index.php"
    And User Entering Username <Username>
    And User Entering Password <Password>
    
   Examples:
|Username|Password|
|"ragavthiyag@gmail.com"|"Tveer7@"|
|"ragavthiiag@gmail.com"|"Tveee7@"|
   

 
