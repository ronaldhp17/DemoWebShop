package com.demowebshop.userinterfaces.purchase;


import net.serenitybdd.screenplay.targets.Target;

public class HomePage {
    public static Target BNT_COMPUTERS = Target.the("Computers section button")
            .locatedBy("//ul[@class='top-menu']//a[normalize-space(text())='Computers']");
    public static Target BTN_DESKTOPS = Target.the("Desktops section button")
            .locatedBy("//ul[@class='top-menu']//a[normalize-space(text())='Desktops']");
    public static Target BTN_SELECTPRODUCT = Target.the("Select the first product")
            .locatedBy("(//div[@class='item-box'])[1]");
    public static Target BTN_ADDTOCART = Target.the("Add to cart button")
            .locatedBy("//input[contains(@id,'add-to-cart-button-')]");
}
