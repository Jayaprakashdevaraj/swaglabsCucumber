Feature: Automate the Swag lab site in cucumber approach

Scenario: Log into the application

Given Enter the user Name "standard_user" 
And Type the password "secret_sauce"
And Click the login button
Then verify the user navigate into Home page or not