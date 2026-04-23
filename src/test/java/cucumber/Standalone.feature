@Tag
Feature: Purchase order from ecommerce website 

Background:
Given I landed on ecommerce page


Scenario Outline:Positiv test for submitting the order
Given Loggin with username <email> and password <password>
When i add product <productName> to cart
And checkout <productName> and submit the order
Then "Thankyou for the order." message is displayed on ConfirmationPage


Examples:
|email   |  password | productName|
|robin@testmail.com|Robin@123| ZARA COAT 3|