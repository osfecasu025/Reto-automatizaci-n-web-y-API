@coffees
Feature: CRUD de Coffees en Tosca Cloud CoffeeShop

  Background:
    * url baseUrl
    * def coffeeSchema = read('coffee-schema.json')
    * def sufijo = java.util.UUID.randomUUID().toString().substring(0, 8)
    * def nombre = 'Coffee QA ' + sufijo
    * def nuevoCoffee = { name: '#(nombre)', description: 'Cafe creado desde Karate' }

  @crud
  Scenario: Crear, consultar, actualizar y eliminar un coffee
    * def creacion = call read('crear-coffee.feature') { coffee: '#(nuevoCoffee)' }
    * def coffeeId = creacion.coffeeId
    * match coffeeId == '#number'

    Given path 'api/v1/Coffees', coffeeId
    When method get
    Then status 200
    And match response == coffeeSchema
    And match response == { id: '#(coffeeId)', name: '#(nombre)', description: '#(nuevoCoffee.description)' }

    * def coffeeActualizado = { id: '#(coffeeId)', name: '#(nombre + " Actualizado")', description: 'Descripcion actualizada' }
    Given path 'api/v1/Coffees'
    And request coffeeActualizado
    When method put
    Then status 200
    And match response == coffeeActualizado

    Given path 'api/v1/Coffees', coffeeId
    When method get
    Then status 200
    And match response == coffeeActualizado

    Given path 'api/v1/Coffees'
    And param id = coffeeId
    When method delete
    * assert responseStatus == 200 || responseStatus == 204

    Given path 'api/v1/Coffees', coffeeId
    When method get
    * assert responseStatus == 404 || responseStatus == 204 || responseStatus == 400

  @ddt
  Scenario Outline: Crear y eliminar el coffee <nombreCoffee>
    * def datos = { name: '<nombreCoffee>', description: '<descripcion>' }
    * def creacion = call read('crear-coffee.feature') { coffee: '#(datos)' }
    * match creacion.response.description == '<descripcion>'

    Given path 'api/v1/Coffees'
    And param id = creacion.coffeeId
    When method delete
    * assert responseStatus == 200 || responseStatus == 204

    Examples:
      | nombreCoffee   | descripcion              |
      | Espresso Reto  | Cafe corto e intenso     |
      | Latte Reto     | Cafe con leche cremosa   |
      | Capuccino Reto | Cafe con espuma de leche |
