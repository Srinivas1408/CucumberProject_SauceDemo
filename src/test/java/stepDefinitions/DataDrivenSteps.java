package stepDefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;
import pages.ProductPage;
import utils.ExcelUtils;

import java.util.List;

public class DataDrivenSteps {

    LoginPage loginPage;
    ProductPage productPage;

    public DataDrivenSteps(LoginPage loginPage, ProductPage productPage) {
        this.loginPage = loginPage;
        this.productPage = productPage;
    }

    @When("User reads login data from Excel file")
    public void userReadsLoginDataFromExcelFile() {
        List<String[]> loginData = ExcelUtils.getLoginData();
        for (String[] row : loginData) {
            loginPage.enterUsername(row[0]);
            loginPage.enterPassword(row[1]);
            loginPage.clickLoginButton();
            productPage.verifyProductPage();
            productPage.clickMenuButton();
            productPage.clickLogoutButton();
            loginPage.verifyLoginPageDisplayed();
        }
    }

    @Then("User verifies data driven login is successful")
    public void userVerifiesDataDrivenLoginIsSuccessful() {
    }
}
