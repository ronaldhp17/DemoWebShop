package com.demowebshop.tasks.purchase;

import com.demowebshop.userinterfaces.purchase.CheckoutPage;
import com.demowebshop.utils.DataGenerator;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

public class FillBillingInfo implements Task {

    public static FillBillingInfo fillInformation() {
        return Tasks.instrumented(FillBillingInfo.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CheckoutPage.LIST_BILLING_ADDRESS),
                Click.on(CheckoutPage.OPT_NEWADDRESS),
                Enter.theValue(DataGenerator.generateRandomFirstName()).into(CheckoutPage.TXT_FIRSTNAME),
                Enter.theValue(DataGenerator.generateRandomLastName()).into(CheckoutPage.TXT_LASTNAME),
                Enter.theValue(DataGenerator.generateRandomEmail()).into(CheckoutPage.TXT_EMAIL),
                Click.on(CheckoutPage.LIST_COUNTRY_BILLING),
                Click.on(CheckoutPage.OPT_COUNTRY_BILLING),
                Enter.theValue(DataGenerator.generateRandomCity()).into(CheckoutPage.TXT_CITY),
                Enter.theValue(DataGenerator.generateRandomAddress()).into(CheckoutPage.TXT_ADDRESS),
                Enter.theValue(DataGenerator.generateZipCode()).into(CheckoutPage.TXT_ZIP),
                Enter.theValue(DataGenerator.generatePhoneNumber()).into(CheckoutPage.TXT_PHONENUMBER),
                Click.on(CheckoutPage.BTN_CONTINUE_BILLING_ADDRESS),
                Click.on(CheckoutPage.BTN_CONTINUE_SHIPPING_ADDRESS),
                Click.on(CheckoutPage.BTN_CONTINUE_SHIPPING_METHOD)
        );
    }
}
