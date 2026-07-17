package com.demowebshop.userinterfaces.purchase;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CartPage {
    public static Target BTN_SHOPPINGCART = Target.the("Shopping cart button")
            .locatedBy("//span[normalize-space(text())='Shopping cart']");
    public static Target CHK_TERMSOFSERVICE = Target.the("Checkbox of terms of service")
            .located(By.id("termsofservice"));
    public static Target BTN_CHECKOUT = Target.the("Checkout button")
            .located(By.id("checkout"));

}
