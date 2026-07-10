package org.example.stepDefinition;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Switch;
import org.example.Tasks.AgregarProductoAlCarrito;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AgregarProductoCarritoStepDefinition {
    @When("se selecciona un producto {string}")
    public void seSeleccionaUnProducto(String nombreProducto) {
        theActorInTheSpotlight().attemptsTo(AgregarProductoAlCarrito.withData(nombreProducto));
    }

    @And("se selecciona en agregar al carrito")
    public void seSeleccionaEnAgregarAlCarrito() {
    }

    @Then("se agrega el producto al carrito con éxito")
    public void seAgregaElProductoAlCarritoConÉxito() {
        System.out.println("Exitoso");
    }
}
