package com.demowebshop.userinterfaces.purchase;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
    public static Target BTN_LOGIN = Target.the("Login button")
            .locatedBy("//a[normalize-space(text())='Log in']");
    public static Target TXT_EMAIL = Target.the("Text field to enter the email")
            .located(By.id("Email"));
    public static Target TXT_PASSWORD = Target.the("Text field to enter the password")
            .located(By.id("Password"));
    public static Target BTN_CONFIRM_LOGIN= Target.the("Confirm Log in button")
            .locatedBy("//input[@value='Log in']");
}
