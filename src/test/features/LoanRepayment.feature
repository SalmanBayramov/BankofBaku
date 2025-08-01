@NeqativTest

Feature: Credit Payment Information Entry
  As a customer, I want to enter my FIN and birth date to make a credit payment.

  Scenario Outline: User enters FIN and birth date and submits payment
    Given the user is on the Credit Payment page
    When the user clicks on Credit Payment
    And the user enters FIN "<fin>"
    And the user enters birth date "<birth_date>"
    And the user clicks the Pay button
    Then a payment failed message is displayed

    Examples:
      | fin     | birth_date |
      | XXXXXXX | 01.01.1995 |
