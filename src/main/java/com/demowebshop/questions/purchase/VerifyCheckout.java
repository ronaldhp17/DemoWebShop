package com.demowebshop.questions.purchase;

import com.demowebshop.userinterfaces.purchase.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.demowebshop.utils.ConfirmationMessages.CONFIRM_CHECKOUT_MESSAGE;

public class VerifyCheckout implements Question<Boolean> {

    public static VerifyCheckout message() {
        return new VerifyCheckout();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String confirmationCheckout = CheckoutPage.LBL_CONFIRM_CHECKOUT.resolveFor(actor).getText();
        return confirmationCheckout.equals(CONFIRM_CHECKOUT_MESSAGE);
    }
}
