Feature: Iniciar sesión usuario

  @Login @FlujoPrueba
  Scenario Outline: Inicio de sesion de un usuario
    Given el usuario esta en la pagina de inicio
    When se inicia sesion con un nombre de usuario "<username>" y contrasenia "<password>"
    Then se realiza el inicio de sesion de manera exitosa
    Examples:
      | username          | password |
      | dianaguerrerouser | passww12 |

