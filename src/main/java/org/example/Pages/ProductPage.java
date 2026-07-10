package org.example.Pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class ProductPage {
    public static final Target BTN_ADD_CART = Target.the("Botón para registrar")
            .located(By.xpath("//a[text()='Add to cart']"));

}
