package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.ProductPage;

public class LoginSteps {

    LoginPage loginPage;
    ProductPage productPage;

    public LoginSteps(LoginPage loginPage, ProductPage productPage) {

        this.loginPage = loginPage;
        this.productPage = productPage;
    }

    // Background Step
    @Given("User should navigate to the application")
    public void userShouldNavigateToTheApplication() {

        loginPage.verifyLoginPageDisplayed();
    }

    @And("User should be login as {string} and {string}")
    public void userShouldBeLoginAsAnd(String username, String password) {

        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("User should clicks login button")
    public void userShouldClicksLoginButton() {

        loginPage.clickLoginButton();
    }

    @Then("User should navigate to the products page")
    public void userShouldNavigateToTheProductsPage() {

        productPage.verifyProductPage();
    }

    @Then("User should see locked out user error message")
    public void userShouldSeeLockedOutUserErrorMessage() {

        loginPage.verifyLockedOutUserErrorMessage();
    }

    @Then("User should see invalid credentials error message")
    public void userShouldSeeInvalidCredentialsErrorMessage() {

        loginPage.verifyInvalidCredentialsMessage();
    }

    @Then("User should see username required error message")
    public void userShouldSeeUsernameRequiredErrorMessage() {

        loginPage.verifyUsernameRequiredMessage();
    }

    @Then("User should see password required error message")
    public void userShouldSeePasswordRequiredErrorMessage() {

        loginPage.verifyPasswordRequiredMessage();
    }

    @And("User clicks the menu button")
    public void userClicksTheMenuButton() {

        productPage.clickMenuButton();
    }

    @And("User clicks the logout button")
    public void userClicksTheLogoutButton() {

        productPage.clickLogoutButton();
    }

    @Then("User account should be logout successfully")
    public void userAccountShouldBeLogoutSuccessfully() {

        loginPage.verifyLoginPageDisplayed();
    }
}