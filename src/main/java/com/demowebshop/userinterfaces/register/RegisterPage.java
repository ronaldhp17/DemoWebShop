package com.demowebshop.userinterfaces.register;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class RegisterPage {
    public static Target BTN_REGISTER = Target.the("Button to register a user").
            locatedBy("//a[normalize-space(text())='Register']");

    public static Target CHK_GENDER = Target.the("Checkbox to select the gender").
            located(By.id("gender-male"));

    public static Target TXT_FIRSTNAME = Target.the("Text field to enter the first name").
            located(By.id("FirstName"));

    public static Target TXT_LASTNAME = Target.the("Text field to enter the last name").
            located(By.id("LastName"));

    public static Target TXT_EMAIL = Target.the("Text field to enter the email").
            located(By.id("Email"));

    public static Target TXT_PASSWORD = Target.the("Text field to enter the password").
            located(By.id("Password"));

    public static Target TXT_CONFIRM_PASSWORD = Target.the("Text field to confirm the password").
            located(By.id("ConfirmPassword"));

    public static Target BTN_CONFIRM_REGISTER = Target.the("Button to confirm the register of a user").
            located(By.id("register-button"));

    public static Target LBL_CONFIRM_MESSAGE = Target.the("Button to confirm the register of a user").
            locatedBy("//div[normalize-space(text())='Your registration completed']");
}
