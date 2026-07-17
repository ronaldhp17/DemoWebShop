package com.demowebshop.questions.register;

import com.demowebshop.userinterfaces.register.RegisterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.demowebshop.utils.ConfirmationMessages.REGISTER_CONFIRM_MESSAGE;

public class VerifyConfirmRegister implements Question<Boolean> {

    public static VerifyConfirmRegister message() {
        return new VerifyConfirmRegister();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String confirmationMessage = RegisterPage.LBL_CONFIRM_MESSAGE.resolveFor(actor).getText();
        return confirmationMessage.equals(REGISTER_CONFIRM_MESSAGE);
    }
}
