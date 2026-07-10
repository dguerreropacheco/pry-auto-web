package org.example.Tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import org.example.Pages.LoginPage;

public class LoginUsuario implements Task {

    private final String username;
    private final String password;

    public LoginUsuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    @Override
    public <T extends Actor> void performAs(T actor){
        actor.attemptsTo(

                Click.on(LoginPage.BTN_ENTER_LOGIN),
                Enter.theValue(username).into(LoginPage.USER_NAME_LOGIN),
                Enter.theValue(password).into(LoginPage.PASS_WORD_LOGIN),
                Click.on(LoginPage.BTN_LOGIN)
        );
    }
    public static Performable withData(String username, String password){

        return new LoginUsuario(username,password);
    }


}
