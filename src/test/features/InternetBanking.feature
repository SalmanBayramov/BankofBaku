@Banking

Feature: Login to Internet Banking

  Scenario Outline: User logs in with customer code and password, saves the account, and navigates to the homepage
    Given The user opens the bank's main page
    When The user clicks on the Internet Banking section
    And The user enters "<code>" as the customer code
    And The user enters "<password>" as the password
    And The user enables the Remember Account option
    And The user clicks the Login button
    Then The user is redirected to the homepage

    Examples:
      | code   | password |
      | 123456 | 654321   |
