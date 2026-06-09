Feature: Login functionality
Scenario: Successful Login with valid credentials
Given  User launches zero web application
And user enters  username
And user enters password
And user clicks on sign in button
Then user should be logged in successfully