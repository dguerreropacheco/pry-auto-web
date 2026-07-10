package org.example.Pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("https://www.demoblaze.com")

public class HomePage extends PageObject {

    public static final Target BTN_SIGN_UP = Target.the("Botón para hacer el registro")
            .located(By.id("signin2"));
    public static final Target USER_NAME = Target.the("Campo de username-sign up")
            .located(By.id("sign-username"));
    public static final Target PASS_WORD = Target.the("Campo de password-sign up")
            .located(By.id("sign-password"));
    public static final Target BTN_REGISTER = Target.the("Botón para registrar")
            .located(By.xpath("//button[text()='Sign up']"));

    public static final Target PRODUCT_NAME = Target.the("Nombre de Producto Seleccionado 1")
            .locatedBy("//a[text()='{0}']");
}
