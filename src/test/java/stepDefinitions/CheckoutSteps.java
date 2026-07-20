package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CheckoutPage;

public class CheckoutSteps {

    CheckoutPage checkoutPage;

    public CheckoutSteps(CheckoutPage checkoutPage) {
        this.checkoutPage = checkoutPage;
    }

    // ======================================
    // Existing Steps (Keep as it is)
    // ======================================

    @And("User enters first name as {string}")
    public void userEntersFirstNameAs(String firstName) {

        checkoutPage.enterFirstName(firstName);
    }

    @And("User enters last name as {string}")
    public void userEntersLastNameAs(String lastName) {

        checkoutPage.enterLastName(lastName);
    }

    @And("User enters postal code as {string}")
    public void userEntersPostalCodeAs(String postalCode) {

        checkoutPage.enterPostalCode(postalCode);
    }

    @When("User clicks continue button")
    public void userClicksContinueButton() {

        checkoutPage.clickContinue();
    }

    @When("User clicks finish button")
    public void userClicksFinishButton() {

        checkoutPage.clickFinish();
    }

    // ======================================
    // Module 4 New Steps
    // ======================================

    @Then("User verify Checkout Information page is displayed")
    public void userVerifyCheckoutInformationPageIsDisplayed() {

        checkoutPage.verifyCheckoutInformationPage();
    }

    @When("User clicks cancel button")
    public void userClicksCancelButton() {

        checkoutPage.clickCancel();
    }

    @Then("User verify first name required error message")
    public void userVerifyFirstNameRequiredErrorMessage() {

        checkoutPage.verifyFirstNameRequiredMessage();
    }

    @Then("User verify last name required error message")
    public void userVerifyLastNameRequiredErrorMessage() {

        checkoutPage.verifyLastNameRequiredMessage();
    }

    @Then("User verify postal code required error message")
    public void userVerifyPostalCodeRequiredErrorMessage() {

        checkoutPage.verifyPostalCodeRequiredMessage();
    }

    @Then("User verify Checkout Overview page is displayed")
    public void userVerifyCheckoutOverviewPageIsDisplayed() {

        checkoutPage.verifyCheckoutOverviewPage();
    }

    @And("User verify payment information")
    public void userVerifyPaymentInformation() {

        checkoutPage.verifyPaymentInformation();
    }

    @And("User verify shipping information")
    public void userVerifyShippingInformation() {

        checkoutPage.verifyShippingInformation();
    }

    @And("User verify total price")
    public void userVerifyTotalPrice() {

        checkoutPage.verifyTotalPrice();
    }

    @Then("User verify order completed successfully")
    public void userVerifyOrderCompletedSuccessfully() {

        checkoutPage.verifyOrderCompleted();
    }

    @When("User clicks back home button")
    public void userClicksBackHomeButton() {

        checkoutPage.clickBackHome();
    }

}