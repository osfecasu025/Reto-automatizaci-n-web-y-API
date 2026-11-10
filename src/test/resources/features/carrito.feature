@compra
Feature: Product purchase
  As a registered customer
  I want to buy a product paying with a credit card
  So that I receive it at my delivery address

  Scenario Outline: Successful purchase of "<product>" with credit card
    Given the user opens Demo Web Shop
    And the user registers with valid data
    And the user logs in with the registered account
    When the user adds the product "<product>" from category "<category>" and subcategory "<subcategory>" to the cart
    And the user goes to checkout from the cart
    And the user fills the delivery data
      | country | <country> |
      | city    | <city>    |
      | address | <address> |
      | zipCode | <zipCode> |
      | phone   | <phone>   |
    And the user pays with credit card
      | type   | Visa             |
      | holder | Barbara Gordon   |
      | number | 4485564059489345 |
      | month  | 04               |
      | year   | 2039             |
      | code   | 123              |
    And the user confirms the order
    Then the user should see the order message "Your order has been successfully processed!"

    Examples:
      | product          | category  | subcategory | country  | city   | address            | zipCode | phone      |
      | 14.1-inch Laptop | Computers | Notebooks   | Colombia | Bogota | Calle 100 No 10-20 | 110111  | 3001234567 |
