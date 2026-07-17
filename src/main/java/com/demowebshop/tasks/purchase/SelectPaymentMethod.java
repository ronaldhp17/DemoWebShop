package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class SelectPaymentMethod implements Task {
    public static SelectPaymentMethod selectMethod() {
        return Tasks.instrumented(SelectPaymentMethod.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CheckoutPage.RDIO_PAYMENT_METHOD),
                Click.on(CheckoutPage.BTN_CONTINUE_PAYMENT_METHOD)
        );
    }
}
