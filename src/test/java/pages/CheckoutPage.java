package pages;

import driverInstance.PageContext;
import org.openqa.selenium.By;
import org.testng.Assert;

public class CheckoutPage {

    PageContext context;

    public CheckoutPage(PageContext context) {
        this.context = context;
    }

    // =====================================================
    // Existing Locators (Module 1,2,3)
    // =====================================================

    private By txtFirstName = By.id("first-name");
    private By txtLastName = By.id("last-name");
    private By txtPostalCode = By.id("postal-code");
    private By btnContinue = By.id("continue");
    private By btnFinish = By.id("finish");

    // =====================================================
    // Module 4 Locators
    // =====================================================

    private By btnCancel = By.id("cancel");

    private By lblCheckoutInformation =
            By.xpath("//span[text()='Checkout: Your Information']");

    private By lblCheckoutOverview =
            By.xpath("//span[text()='Checkout: Overview']");

    private By lblPaymentInformation =
            By.xpath("//div[text()='Payment Information:']");

    private By lblShippingInformation =
            By.xpath("//div[text()='Shipping Information:']");

    private By lblPriceTotal =
            By.xpath("//div[contains(text(),'Price Total')]");

    private By lblCompleteHeader =
            By.className("complete-header");

    private By btnBackHome =
            By.id("back-to-products");

    private By lblProducts =
            By.xpath("//span[text()='Products']");

    private By txtError =
            By.xpath("//h3[@data-test='error']");

    // =====================================================
    // Existing Methods (Module 1,2,3)
    // =====================================================

    public void enterFirstName(String firstName) {

        context.getDriver()
                .findElement(txtFirstName)
                .clear();

        context.getDriver()
                .findElement(txtFirstName)
                .sendKeys(firstName);
    }

    public void enterLastName(String lastName) {

        context.getDriver()
                .findElement(txtLastName)
                .clear();

        context.getDriver()
                .findElement(txtLastName)
                .sendKeys(lastName);
    }

    public void enterPostalCode(String postalCode) {

        context.getDriver()
                .findElement(txtPostalCode)
                .clear();

        context.getDriver()
                .findElement(txtPostalCode)
                .sendKeys(postalCode);
    }

    public void clickContinue() {

        context.getDriver()
                .findElement(btnContinue)
                .click();
    }

    public void clickFinish() {

        context.getDriver()
                .findElement(btnFinish)
                .click();
    }

    // =====================================================
    // Module 4 Methods
    // =====================================================

    public void verifyCheckoutInformationPage() {

        String actual = context.getDriver()
                .findElement(lblCheckoutInformation)
                .getText();

        Assert.assertEquals(actual,
                "Checkout: Your Information");
    }

    public void clickCancel() {

        context.getDriver()
                .findElement(btnCancel)
                .click();
    }

    public void verifyFirstNameRequiredMessage() {

        String actual = context.getDriver()
                .findElement(txtError)
                .getText();

        Assert.assertEquals(actual,
                "Error: First Name is required");
    }

    public void verifyLastNameRequiredMessage() {

        String actual = context.getDriver()
                .findElement(txtError)
                .getText();

        Assert.assertEquals(actual,
                "Error: Last Name is required");
    }

    public void verifyPostalCodeRequiredMessage() {

        String actual = context.getDriver()
                .findElement(txtError)
                .getText();

        Assert.assertEquals(actual,
                "Error: Postal Code is required");
    }

    public void verifyCheckoutOverviewPage() {

        String actual = context.getDriver()
                .findElement(lblCheckoutOverview)
                .getText();

        Assert.assertEquals(actual,
                "Checkout: Overview");
    }

    public void verifyPaymentInformation() {

        Assert.assertTrue(
                context.getDriver()
                        .findElement(lblPaymentInformation)
                        .isDisplayed()
        );
    }

    public void verifyShippingInformation() {

        Assert.assertTrue(
                context.getDriver()
                        .findElement(lblShippingInformation)
                        .isDisplayed()
        );
    }

    public void verifyTotalPrice() {

        Assert.assertTrue(
                context.getDriver()
                        .findElement(lblPriceTotal)
                        .isDisplayed()
        );
    }

    public void verifyOrderCompleted() {

        String actual = context.getDriver()
                .findElement(lblCompleteHeader)
                .getText();

        Assert.assertEquals(actual,
                "Thank you for your order!");
    }

    public void clickBackHome() {

        context.getDriver()
                .findElement(btnBackHome)
                .click();
    }

    public void verifyProductsPage() {

        String actual = context.getDriver()
                .findElement(lblProducts)
                .getText();

        Assert.assertEquals(actual,
                "Products");
    }

}