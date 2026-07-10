package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import org.example.Pages.HomePage;
import org.example.Pages.ProductPage;

public class AgregarProductoAlCarrito implements Task {

    private final String nombreProducto;

    public AgregarProductoAlCarrito(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    @Override
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(
                Click.on(HomePage.PRODUCT_NAME.of(nombreProducto)),
                Click.on(ProductPage.BTN_ADD_CART)
        );
    }
    public static Performable withData(String nombreProducto){
        return new AgregarProductoAlCarrito(nombreProducto);
    }

}
