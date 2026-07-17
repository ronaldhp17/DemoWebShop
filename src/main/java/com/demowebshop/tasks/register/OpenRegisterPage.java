package com.demowebshop.tasks.register;

import com.demowebshop.userinterfaces.register.RegisterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class OpenRegisterPage implements Task {


    public static OpenRegisterPage page() {
        return Tasks.instrumented(OpenRegisterPage.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(RegisterPage.BTN_REGISTER)
        );
    }
}
