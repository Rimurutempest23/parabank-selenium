@pagos
Feature: Pago de servicios desde ParaBank

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario Outline: Pagar un recibo desde la cuenta principal
    When paga el recibo del beneficiario con estos datos:
      | campo       | valor        |
      | beneficiario| <beneficiario>|
      | monto       | <monto>      |
    Then el pago queda confirmado con título "Bill Payment Complete"
    And ve el mensaje de pago para "<beneficiario>" por "<monto>"

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones @regresion
  Scenario: Rechazar cuentas de pago que no coinciden
    When intenta pagar con una cuenta de verificación distinta
    Then ve el error de pago "The account numbers do not match."
