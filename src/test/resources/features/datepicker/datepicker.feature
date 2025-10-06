Feature:JQuery Datepicker
  como usuario quiero ingresar a JQuery Datepicker a selecionar fechas

  @1
  Scenario: Reserva de una cita seleccionando una fecha en el calendario
    Given Abro la pagina principal de JQuery Datepicker
    When En el campo Date Selecciono el día 15 del mes actual
    Then Valido que la fecha seleccionada 10/15/2025 aparece en el campo de texto

  @2
  Scenario Outline: Selección de una fecha específica en un mes diferente
    Given Abro la pagina principal de JQuery Datepicker
     When Navego hasta el próximo mes selecciono el dia <dia>
    Then Valido que la fecha seleccionada <expected> aparece en el campo de texto
  Examples:
  |dia| expected  |
  |10 | 11/10/2025|

  @3
  Scenario: Validación de campo bloqueado
      Given Abro la pagina principal de JQuery Datepicker
      When Intento ingresar una fecha manualmente en el campo de texto
    Then Valido que no se permite la edición manual