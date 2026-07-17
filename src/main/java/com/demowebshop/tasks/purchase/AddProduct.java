package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class AddProduct implements Task {
    public static AddProduct toCart() {
        return Tasks.instrumented(AddProduct.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(HomePage.BTN_SELECTPRODUCT),
                Click.on(HomePage.BTN_ADDTOCART)
        );
    }
}
