package org.example.Pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("https://www.demoblaze.com")

public class LoginPage extends PageObject {

    public static final Target BTN_ENTER_LOGIN = Target.the("Botón para ingresar a iniciar sesión")
            .located(By.id("login2"));
    public static final Target USER_NAME_LOGIN = Target.the("Campo de username-login")
            .located(By.id("loginusername"));
    public static final Target PASS_WORD_LOGIN = Target.the("Campo de password-login")
            .located(By.id("loginpassword"));
    public static final Target BTN_LOGIN = Target.the("Botón para iniciar sesión")
            .located(By.xpath("//button[text()='Log in']"));

}
