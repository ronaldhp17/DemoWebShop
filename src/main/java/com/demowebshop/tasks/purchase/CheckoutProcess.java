package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class CheckoutProcess implements Task {
    public static CheckoutProcess checkout() {
        return Tasks.instrumented(CheckoutProcess.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.CHK_TERMSOFSERVICE),
                Click.on(CartPage.BTN_CHECKOUT)
        );
    }
}
