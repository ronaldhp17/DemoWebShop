package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.LoginPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class OpenLoginPage implements Task {

    public static OpenLoginPage page() {
        return Tasks.instrumented(OpenLoginPage.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(LoginPage.BTN_LOGIN)
        );
    }
}
