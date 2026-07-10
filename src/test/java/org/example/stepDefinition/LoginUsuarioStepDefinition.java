package org.example.stepDefinition;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Tasks.LoginUsuario;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginUsuarioStepDefinition {

    @When("se inicia sesion con un nombre de usuario {string} y contrasenia {string}")
    public void seIniciaSesionConUnNombreDeUsuarioYContrasenia(String usuario, String password) {
        theActorInTheSpotlight().attemptsTo(LoginUsuario.withData(usuario,password));
    }

    @Then("se realiza el inicio de sesion de manera exitosa")
    public void seRealizaElInicioDeSesionDeManeraExitosa() {
        System.out.println("Exitoso");
    }

}
