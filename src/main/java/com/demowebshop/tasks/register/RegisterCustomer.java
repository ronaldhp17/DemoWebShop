package com.demowebshop.tasks.register;

import com.demowebshop.userinterfaces.register.RegisterPage;
import com.demowebshop.utils.DataGenerator;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.demowebshop.utils.CredentialsConstants.PASSWORD_REGISTER;

public class RegisterCustomer implements Task {


    public static RegisterCustomer register() {
        return Tasks.instrumented(RegisterCustomer.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(RegisterPage.CHK_GENDER),
                Enter.theValue(DataGenerator.generateRandomFirstName()).into(RegisterPage.TXT_FIRSTNAME),
                Enter.theValue(DataGenerator.generateRandomLastName()).into(RegisterPage.TXT_LASTNAME),
                Enter.theValue(DataGenerator.generateRandomEmail()).into(RegisterPage.TXT_EMAIL),
                Enter.theValue(PASSWORD_REGISTER).into(RegisterPage.TXT_PASSWORD),
                Enter.theValue(PASSWORD_REGISTER).into(RegisterPage.TXT_CONFIRM_PASSWORD)
        );
    }
}
