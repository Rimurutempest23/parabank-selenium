@registro
Feature: Registro de clientes ParaBank

  @smoke @regresion
  Scenario: Crear un cliente con datos válidos
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    And completa el formulario de registro:
      | campo        | valor          |
      | nombre       | Ana            |
      | apellido     | Pruebas        |
      | direccion    | 123 Test Street|
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 999888777      |
      | ssn          | 123-45-6789    |
      | clave        | Prueba123      |
      | confirmacion | Prueba123      |
    Then confirma el título de bienvenida del usuario generado
    And ve el mensaje "Your account was created successfully. You are now logged in."

  @validaciones @regresion
  Scenario Outline: Rechazar información incompleta o inconsistente
    Given que Ana está en la página principal de ParaBank
    When elige la opción de registrarse
    And completa el formulario de registro:
      | campo        | valor          |
      | nombre       | <nombre>       |
      | apellido     | Pruebas        |
      | direccion    | 123 Test Street|
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 999888777      |
      | ssn          | <ssn>          |
      | clave        | Prueba123      |
      | confirmacion | <confirmacion> |
    Then ve el error "<error>"

    Examples:
      | nombre | ssn         | confirmacion | error                               |
      |        | 123-45-6789 | Prueba123    | First name is required.             |
      | Ana    |             | Prueba123    | Social Security Number is required. |
      | Ana    | 123-45-6789 | Diferente    | Passwords did not match.            |
