@Card

Feature: Bank of Baku Credit Card Order
  As a customer, I want to order a credit card by providing required details

  Scenario Outline: Credit Card Order
    Given the user is on the Bank of Baku website
    When the user selects the credit card and clicks on the Order button for credit
    And the user enters the mobile number "<phone>"
    And the user enters the FIN code "<fin>"
    And the user verifies the identity with code "<ceriya Number>"
    And the user submits the form
    Then the Your order has been received message is displayed

    Examples:
      | phone      | fin     | ceriya Number |
      | 0501234567 | ABC1234 | 1234567       |
