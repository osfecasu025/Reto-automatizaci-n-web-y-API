@ignore
Feature: Crear un coffee

  Scenario: Crear coffee y devolver su id
    * def coffeeSchema = read('coffee-schema.json')
    Given url baseUrl
    And path 'api/v1/Coffees'
    And request coffee
    When method post
    Then status 200
    And match response == coffeeSchema
    And match response.name == coffee.name
    * def coffeeId = response.id
