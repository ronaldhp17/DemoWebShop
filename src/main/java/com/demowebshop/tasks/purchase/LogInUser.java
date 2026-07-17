package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.LoginPage;
import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

public class LogInUser implements Task {

    public static LogInUser login() {
        return Tasks.instrumented(LogInUser.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        EnvironmentVariables environmentVariables = SystemEnvironmentVariables.createEnvironmentVariables();
        EnvironmentSpecificConfiguration config = EnvironmentSpecificConfiguration.from(environmentVariables);

        actor.attemptsTo(
                Enter.theValue(config.getProperty("login.username")).into(LoginPage.TXT_EMAIL),
                Enter.theValue(config.getProperty("login.password")).into(LoginPage.TXT_PASSWORD),
                Click.on(LoginPage.BTN_CONFIRM_LOGIN)
        );
    }
}