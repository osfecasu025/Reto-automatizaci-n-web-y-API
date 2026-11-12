# Reto de automatización - Demo Web Shop y API CoffeeShop

Automatización web de registro y compra en Demo Web Shop, y automatización de la API de Coffees.

## Las tecnologias que se usaron

- Java 17 y Maven
- Serenity BDD con patrón Screenplay
- Cucumber (Gherkin)
- Karate DSL para la API
- Google Chrome

## Estructura

```
Reto de automatización - Demo Web Shop y API CoffeeShop
├── src/main/java/com/fdymain
│   ├── interactions   acciones pequeñas (clic con espera)
│   ├── models         datos del usuario, envío y tarjeta
│   ├── questions      validaciones
│   ├── tasks          acciones del usuario (registrarse, comprar, pagar)
│   ├── ui             localizadores de cada página
│   └── utils          datos dinámicos y constantes
├── src/test
│   ├── java/com/fdymain/runners           runner
│   ├── java/com/fdymain/stepDefinitions   pasos de Cucumber
│   └── resources/features                 registro.feature y carrito.feature
├── api-karate         proyecto de la API con Karate
└── evidencias         capturas de los reportes
```

## Requisitos

- Java 17
- Maven
- Google Chrome

## Cómo ejecutar

### Web

Desde la carpeta principal:

```
mvn clean verify
```

Solo registro:

```
mvn clean verify "-Dcucumber.filter.tags=@registro"
```

Solo compra:

```
mvn clean verify "-Dcucumber.filter.tags=@compra"
```

Reporte: `target/site/serenity/index.html`

### API

```
cd api-karate
mvn clean test
```

Reporte: `api-karate/target/karate-reports/karate-summary.html`

## Qué se automatizó

### Web

1. Registro de un usuario nuevo y validación del mensaje "Your registration completed".
2. Inicio de sesión con el usuario registrado.
3. Selección de categoría, subcategoría y producto, y agregar al carrito.
4. Checkout con datos de entrega.
5. Pago con tarjeta de crédito Visa.
6. Confirmación de la orden y validación del mensaje "Your order has been successfully processed!".

### API

1. Crear un coffee.
2. Consultar el coffee creado.
3. Actualizar el coffee.
4. Eliminar el coffee.
5. Validar que el coffee ya no existe.

