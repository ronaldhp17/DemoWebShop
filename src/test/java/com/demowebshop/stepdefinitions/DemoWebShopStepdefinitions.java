package com.demowebshop.stepdefinitions;

import com.demowebshop.questions.purchase.VerifyCheckout;
import com.demowebshop.questions.register.VerifyConfirmRegister;
import com.demowebshop.tasks.purchase.*;
import com.demowebshop.tasks.register.ConfirmRegistration;
import com.demowebshop.tasks.register.Navigate;
import com.demowebshop.tasks.register.OpenRegisterPage;
import com.demowebshop.tasks.register.RegisterCustomer;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import org.hamcrest.Matchers;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class DemoWebShopStepdefinitions {

    @Given("the user navitates to the demowebshop page")
    public void theUserNavitatesToTheDemowebshopPage() {
        OnStage.theActorCalled("actor").wasAbleTo(Navigate.toDemoWebShop());
    }

    @Given("the user clicks the Register option")
    public void theUserClicksTheRegisterOption() {
        OnStage.theActorInTheSpotlight().attemptsTo(OpenRegisterPage.page());

    }

    @When("fill out the registration form with your gender, first name, last name, an email address, and a valid password")
    public void fillOutTheRegistrationFormWithYourGenderFirstNameLastNameAnEmailAddressAndAValidPassword() {
        OnStage.theActorInTheSpotlight().attemptsTo(RegisterCustomer.register());

    }

    @When("click the Register button")
    public void clickTheRegisterButton() {
        OnStage.theActorInTheSpotlight().attemptsTo(ConfirmRegistration.confirm());
    }

    @Then("the system should display the confirmation message “Your registration completed”")
    public void theSystemShouldDisplayTheConfirmationMessageYourRegistrationCompleted() {
        OnStage.theActorInTheSpotlight().should(seeThat(VerifyConfirmRegister.message(), Matchers.is(true)));
    }

    //purchase a product

    @Given("the user logs in")
    public void theUserLogsIn() {
        OnStage.theActorInTheSpotlight().attemptsTo(OpenLoginPage.page(), LogInUser.login());
    }

    @Given("the user navigates to the Computers category and the Desktops subcategory")
    public void theUserNavigatesToTheComputersCategoryAndTheDesktopsSubcategory() {
        OnStage.theActorInTheSpotlight().attemptsTo(OpenSectionPage.page());
    }

    @When("add one product to the shopping cart")
    public void addOneProductToTheShoppingCart() {
        OnStage.theActorInTheSpotlight().attemptsTo(AddProduct.toCart());
    }

    @When("go to the shopping cart")
    public void goToTheShoppingCart() {
    OnStage.theActorInTheSpotlight().attemptsTo(OpenCart.open());
    }

    @When("accept the terms and conditions and click Checkout")
    public void acceptTheTermsAndConditionsAndClickCheckout() {
        OnStage.theActorInTheSpotlight().attemptsTo(CheckoutProcess.checkout());
    }

    @When("fills in the requested billing and shipping information")
    public void fillsInTheRequestedBillingAndShippingInformation() {
        OnStage.theActorInTheSpotlight().attemptsTo(FillBillingInfo.fillInformation());
    }

    @When("select Credit Card as the payment method")
    public void selectCreditCardAsThePaymentMethod() {
        OnStage.theActorInTheSpotlight().attemptsTo(SelectPaymentMethod.selectMethod());
    }

    @When("fill in the payment method information")
    public void fillInThePaymentMethodInformation() {
        OnStage.theActorInTheSpotlight().attemptsTo(FillPaymentInfo.fillInformation());
    }

    @When("confirm the order")
    public void confirmTheOrder() {
        OnStage.theActorInTheSpotlight().attemptsTo(ConfirmCheckout.confirm());
    }

    @Then("the system should display the confirmation message “Your order has been successfully processed!”")
    public void theSystemShouldDisplayTheConfirmationMessageYourOrderHasBeenSuccessfullyProcessed() {
        OnStage.theActorInTheSpotlight().should(seeThat(VerifyCheckout.message(), Matchers.is(true)));
    }

}
