package com.demowebshop.userinterfaces.purchase;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CheckoutPage {
    public static Target LIST_BILLING_ADDRESS = Target.the("List to select address")
            .located(By.id("billing-address-select"));
    public static Target OPT_NEWADDRESS = Target.the("Select option New Address")
            .locatedBy("//select[@id='billing-address-select']//option[normalize-space(text())='New Address']");
    public static Target TXT_FIRSTNAME = Target.the("Text field to enter the first name")
            .located(By.id("BillingNewAddress_FirstName"));
    public static Target TXT_LASTNAME = Target.the("Text field to enter the last name")
            .located(By.id("BillingNewAddress_LastName"));
    public static Target TXT_EMAIL = Target.the("Text field to enter the email")
            .located(By.id("BillingNewAddress_Email"));
    public static Target LIST_COUNTRY_BILLING = Target.the("List to select country")
            .located(By.id("BillingNewAddress_CountryId"));
    public static Target OPT_COUNTRY_BILLING = Target.the("Select option country billing")
            .locatedBy("//option[normalize-space(text())='United States']");
    public static Target TXT_CITY = Target.the("Text field to enter the city to billing")
            .located(By.id("BillingNewAddress_City"));
    public static Target TXT_ADDRESS = Target.the("Text field to enter the address to billing")
            .located(By.id("BillingNewAddress_Address1"));
    public static Target TXT_ZIP = Target.the("Text field to enter the postal code to billing")
            .located(By.id("BillingNewAddress_ZipPostalCode"));
    public static Target TXT_PHONENUMBER = Target.the("Text field to enter the phone number to billing")
            .located(By.id("BillingNewAddress_PhoneNumber"));
    public static Target BTN_CONTINUE_BILLING_ADDRESS = Target.the("next section button")
            .locatedBy("//input[@title='Continue' and @onclick='Billing.save()']");
    public static Target BTN_CONTINUE_SHIPPING_ADDRESS = Target.the("next section button")
            .locatedBy("//input[@title='Continue' and @onclick='Shipping.save()']");
    public static Target BTN_CONTINUE_SHIPPING_METHOD = Target.the("shipping method continue button")
            .locatedBy("//div[@id='checkout-step-shipping-method']//input[@value='Continue']");
    public static Target RDIO_PAYMENT_METHOD = Target.the("Radio button to select the payment method")
            .located(By.id("paymentmethod_2"));
    public static Target BTN_CONTINUE_PAYMENT_METHOD = Target.the("continue payment method button")
            .locatedBy("//div[@id='payment-method-buttons-container']//input[@type='button']");
    public static Target TXT_CARDHOLDER_NAME = Target.the("Text fielt to enter the cardholder name")
            .located(By.id("CardholderName"));
    public static Target TXT_CARD_NUMBER = Target.the("Text fielt to enter the card number")
            .located(By.id("CardNumber"));
    public static Target LIST_EXPIRE_MONTH = Target.the("List to select expire month of card")
            .located(By.id("ExpireMonth"));
    public static Target OPTION_EXPIRE_MONTH = Target.the("select option expire month")
            .locatedBy("//select[@id='ExpireMonth']//option[normalize-space(text())='{0}']");
    public static Target LIST_EXPIRE_YEAR = Target.the("List to select expire year of card")
            .located(By.id("ExpireYear"));
    public static Target OPTION_EXPIRE_YEAR = Target.the("Select option expire year")
            .locatedBy("//select[@id='ExpireYear']//option[normalize-space(text())='{0}']");
    public static Target TXT_CARDCODE = Target.the("Text field to insert the card code")
            .located(By.id("CardCode"));
    public static Target BTN_CONTINUE_PAYMENT_INFO = Target.the("Continue next section button")
            .locatedBy("//div[@id='payment-info-buttons-container']//input[@type='button']");
    public static Target BTN_CONFIRM = Target.the("Confirm checkout button")
            .locatedBy("//div[@id='confirm-order-buttons-container']//input[@type='button']");
    public static Target LBL_CONFIRM_CHECKOUT = Target.the("confirmation checkout message")
            .locatedBy("//strong[normalize-space(text())='Your order has been successfully processed!']");
}
