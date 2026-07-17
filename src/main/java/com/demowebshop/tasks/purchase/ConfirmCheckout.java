package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class ConfirmCheckout implements Task {
    public static ConfirmCheckout confirm() {
        return Tasks.instrumented(ConfirmCheckout.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CheckoutPage.BTN_CONFIRM)
        );
    }
}
