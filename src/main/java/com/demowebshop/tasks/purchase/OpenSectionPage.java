package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.HomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.MoveMouse;

public class OpenSectionPage implements Task {
    public static OpenSectionPage page() {
        return Tasks.instrumented(OpenSectionPage.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                MoveMouse.to(HomePage.BNT_COMPUTERS),
                Click.on(HomePage.BTN_DESKTOPS)
        );
    }
}
