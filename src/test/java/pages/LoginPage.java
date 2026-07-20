package pages;

import driverInstance.PageContext;
import org.openqa.selenium.By;
import org.testng.Assert;

public class LoginPage {

    PageContext context;

    public LoginPage(PageContext context) {
        this.context = context;
    }

    // Locators
    private By txtUsername = By.id("user-name");
    private By txtPassword = By.id("password");
    private By btnLogin = By.id("login-button");
    private By txtErrorMessage = By.xpath("//h3[@data-test='error']");

    // Verify Login Page
    public void verifyLoginPageDisplayed() {

        Assert.assertTrue(
                context.getDriver()
                        .findElement(btnLogin)
                        .isDisplayed(),
                "Login page is not displayed."
        );
    }

    // Enter Username
    public void enterUsername(String username) {

        context.getDriver()
                .findElement(txtUsername)
                .clear();

        context.getDriver()
                .findElement(txtUsername)
                .sendKeys(username);
    }

    // Enter Password
    public void enterPassword(String password) {

        context.getDriver()
                .findElement(txtPassword)
                .clear();

        context.getDriver()
                .findElement(txtPassword)
                .sendKeys(password);
    }

    // Click Login Button
    public void clickLoginButton() {

        context.getDriver()
                .findElement(btnLogin)
                .click();
    }

    // Verify Invalid Username / Password
    public void verifyInvalidCredentialsMessage() {

        String actual = context.getDriver()
                .findElement(txtErrorMessage)
                .getText();

        Assert.assertEquals(
                actual,
                "Epic sadface: Username and password do not match any user in this service"
        );
    }

    // Verify Locked User
    public void verifyLockedOutUserErrorMessage() {

        String actual = context.getDriver()
                .findElement(txtErrorMessage)
                .getText();

        Assert.assertEquals(
                actual,
                "Epic sadface: Sorry, this user has been locked out."
        );
    }

    // Verify Username Required
    public void verifyUsernameRequiredMessage() {

        String actual = context.getDriver()
                .findElement(txtErrorMessage)
                .getText();

        Assert.assertEquals(
                actual,
                "Epic sadface: Username is required"
        );
    }

    // Verify Password Required
    public void verifyPasswordRequiredMessage() {

        String actual = context.getDriver()
                .findElement(txtErrorMessage)
                .getText();

        Assert.assertEquals(
                actual,
                "Epic sadface: Password is required"
        );
    }
}