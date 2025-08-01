@LoanApplication

Feature: Nağd Kredit Müraciəti
  As a customer, I want to apply for a personal loan so that I can get cash easily.

  Scenario Outline: User applies for a cash loan
    Given the user is on the Bank of Baku homepage and navigates to the credit page
    When The user clicks the Apply button.
    When The user reviews the terms and conditions.
    And The user selects a loan amount "<amount>"
    And The user selects the term "<term>"
    And The user clicks to apply
    And The user enters the phone number "<phone>"
    And The user enters the FIN "<fin>"
    And When the user applies for a loan with "<personal_details>"
    And The user clicks Müraciət et
    Then A success confirmation message is displayed

    Examples:
      | amount | term | phone     | fin     | personal_details |
      | 5000   | 12   | 510000000 | XXXXXXX | 1234567          |
