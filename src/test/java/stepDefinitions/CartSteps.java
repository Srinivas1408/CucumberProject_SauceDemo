package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.CartPage;

public class CartSteps {

    CartPage cartPage;

    public CartSteps(CartPage cartPage) {
        this.cartPage = cartPage;
    }

    // =====================================
    // Existing Steps (Module 1 & Module 2)
    // =====================================

    @When("User clicks Checkout button")
    public void userClicksCheckoutButton() {

        cartPage.clickCheckout();
    }

    @When("User clicks Continue Shopping button")
    public void userClicksContinueShoppingButton() {

        cartPage.clickContinueShopping();
    }

    // =====================================
    // Module 3 Steps
    // =====================================

    @And("User clicks cart icon")
    public void userClicksCartIcon() {

        cartPage.clickCartIcon();
    }

    @Then("User verify cart page is displayed")
    public void userVerifyCartPageIsDisplayed() {

        cartPage.verifyCartPageDisplayed();
    }

    @Then("User verify Backpack product name")
    public void userVerifyBackpackProductName() {

        cartPage.verifyBackpackName();
    }

    @Then("User verify Backpack product price")
    public void userVerifyBackpackProductPrice() {

        cartPage.verifyBackpackPrice();
    }

    @Then("User verify Backpack quantity")
    public void userVerifyBackpackQuantity() {

        cartPage.verifyBackpackQuantity();
    }

    @Then("User verify Backpack removed successfully")
    public void userVerifyBackpackRemovedSuccessfully() {

        cartPage.verifyBackpackRemoved();
    }

    @Then("User verify three products are displayed in cart")
    public void userVerifyThreeProductsAreDisplayedInCart() {

        cartPage.verifyThreeProductsDisplayed();
    }

}