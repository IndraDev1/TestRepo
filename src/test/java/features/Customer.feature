Feature: Customer Sanity Test

@Customer
Scenario: Customer Sanity Test

Given User is on the Home page
And user enters "visadmin" and "Admin@123"
Then user clicks on login button
And I fill the form for "<TestCaseId>"
And I edit the Customer Details for "<TestCaseId>"
Then I add a credit card in the wallet for "<TestCaseId>"
And I initiate a payment using customer wallet for "<TestCaseId>"


Examples:
  | TestCaseId |
  | TC_01      |
  #| TC_02      |




