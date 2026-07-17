package com.demowebshop.tasks.register;

import com.demowebshop.utils.UrlConstants;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class Navigate implements Task {

    public static Navigate toDemoWebShop() {
        return Tasks.instrumented(Navigate.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.wasAbleTo(
                Open.url(UrlConstants.BASE_URL)
        );
    }
}
