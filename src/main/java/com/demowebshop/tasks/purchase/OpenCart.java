package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.CartPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class OpenCart implements Task {
    public static OpenCart open() {
        return Tasks.instrumented(OpenCart.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CartPage.BTN_SHOPPINGCART)
        );
    }
}
