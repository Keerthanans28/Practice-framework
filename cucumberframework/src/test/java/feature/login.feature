Feature: login scenario
Scenario Outline:verify user can login with valid creadentials
Given user launch <url> the application
  When  user enters <username> and <password>
  When  clicks the login button
  Then user should be navigated to the home page
  
  
 Examples:


|url||username | password |
|https://practice.expandtesting.com/login|| testDemo | 12345 |