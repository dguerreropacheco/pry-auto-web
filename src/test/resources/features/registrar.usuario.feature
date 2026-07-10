Feature: Registrar usuario

  @Registrar @FlujoPrueba
  Scenario Outline: Registrar un usuario
    Given el usuario esta en la pagina de inicio
    When se registra con un nombre de usuario "<username>" y contrasenia "<password>"
    Then se realiza el registro de manera exitosa
    Examples:
      | username          | password |
      | dianaguerrerouser | passww12 |


