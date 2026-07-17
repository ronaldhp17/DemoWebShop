package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.demowebshop.utils.PaymentData.*;

public class FillPaymentInfo implements Task {
    public static FillPaymentInfo fillInformation() {
        return Tasks.instrumented(FillPaymentInfo.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(CARDHOLDER_NAME).into(CheckoutPage.TXT_CARDHOLDER_NAME),
                Enter.theValue(CARD_NUMBER).into(CheckoutPage.TXT_CARD_NUMBER),
                Click.on(CheckoutPage.LIST_EXPIRE_MONTH),
                Click.on(CheckoutPage.OPTION_EXPIRE_MONTH.of(EXPIRE_MONTH)),
                Click.on(CheckoutPage.LIST_EXPIRE_YEAR),
                Click.on(CheckoutPage.OPTION_EXPIRE_YEAR.of(EXPIRE_YEAR)),
                Enter.theValue(CARD_CODE).into(CheckoutPage.TXT_CARDCODE),
                Click.on(CheckoutPage.BTN_CONTINUE_PAYMENT_INFO)
        );
    }
}
