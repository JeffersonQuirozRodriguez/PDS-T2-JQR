Feature: Practice Form
  Como usuario del formulario
  Quiero registrar mis datos
  Para validar el funcionamiento del formulario

  Scenario: Registro exitoso con campos obligatorios
    Given el usuario navega al Practice Form
    When ingresa el nombre "Jefferson"
    And ingresa el apellido "Quiroz"
    And selecciona el genero "Male"
    And ingresa el numero movil "9998887771"
    And hace clic en Submit
    Then debe aparecer el modal de confirmacion
    And el titulo del modal debe ser "Thanks for submitting the form"
    And el modal debe mostrar el nombre completo "Jefferson Quiroz"

  Scenario: Registro con campos adicionales
    Given el usuario navega al Practice Form
    When ingresa el nombre "Jefferson"
    And ingresa el apellido "Quiroz"
    And ingresa el email "jefferson@gmail.com"
    And selecciona el genero "Male"
    And ingresa el numero movil "9998887771"
    And selecciona el hobby "Music"
    And ingresa la direccion "Manzana E"
    And hace clic en Submit
    Then debe aparecer el modal de confirmacion
    And el modal debe mostrar el nombre completo "Jefferson Quiroz"

  Scenario: Validacion de formulario incompleto
    Given el usuario navega al Practice Form
    When hace clic en Submit
    Then el modal no debe aparecer
    And los campos obligatorios deben marcarse en rojo

