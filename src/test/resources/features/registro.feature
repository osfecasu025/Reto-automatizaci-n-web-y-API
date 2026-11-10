@registro
Feature: User registration
  As a Demo Web Shop customer
  I want to create an account
  So that I can buy products

  Scenario: Successful registration
    Given the user opens Demo Web Shop
    When the user registers with valid data
    Then the user should see the registration message "Your registration completed"
