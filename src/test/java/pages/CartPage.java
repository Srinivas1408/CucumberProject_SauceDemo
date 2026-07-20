package pages;

import driverInstance.PageContext;
import org.openqa.selenium.By;
import org.testng.Assert;

public class CartPage {

    PageContext context;

    public CartPage(PageContext context) {
        this.context = context;
    }

    // =========================
    // Existing Locators (Module 1 & 2)
    // =========================

    private By btnCheckout = By.id("checkout");
    private By btnContinueShopping = By.id("continue-shopping");
    private By cartBadge = By.className("shopping_cart_badge");

    // =========================
    // Module 3 Locators
    // =========================

    private By cartIcon = By.className("shopping_cart_link");

    private By cartTitle = By.xpath("//span[text()='Your Cart']");

    private By backpackName = By.xpath("//div[text()='Sauce Labs Backpack']");

    private By backpackPrice = By.className("inventory_item_price");

    private By backpackQuantity = By.className("cart_quantity");

    private By removeBackpack = By.id("remove-sauce-labs-backpack");

    private By cartItems = By.className("cart_item");

    private By checkoutInformation =
            By.xpath("//span[text()='Checkout: Your Information']");

    // ====================================================
    // Existing Methods (Module 1 & Module 2)
    // ====================================================

    public void clickCheckout() {

        context.getDriver()
                .findElement(btnCheckout)
                .click();
    }

    public void clickContinueShopping() {

        context.getDriver()
                .findElement(btnContinueShopping)
                .click();
    }

    public void verifyCartBadge(String expectedCount) {

        String actual =
                context.getDriver()
                        .findElement(cartBadge)
                        .getText();

        Assert.assertEquals(actual, expectedCount);
    }

    // ====================================================
    // Module 3 Methods
    // ====================================================

    public void clickCartIcon() {

        context.getDriver()
                .findElement(cartIcon)
                .click();
    }

    public void verifyCartPageDisplayed() {

        String actual =
                context.getDriver()
                        .findElement(cartTitle)
                        .getText();

        Assert.assertEquals(actual, "Your Cart");
    }

    public void verifyBackpackName() {

        String actual =
                context.getDriver()
                        .findElement(backpackName)
                        .getText();

        Assert.assertEquals(actual, "Sauce Labs Backpack");
    }

    public void verifyBackpackPrice() {

        String actual =
                context.getDriver()
                        .findElement(backpackPrice)
                        .getText();

        Assert.assertEquals(actual, "$29.99");
    }

    public void verifyBackpackQuantity() {

        String actual =
                context.getDriver()
                        .findElement(backpackQuantity)
                        .getText();

        Assert.assertEquals(actual, "1");
    }

    public void removeBackpack() {

        context.getDriver()
                .findElement(removeBackpack)
                .click();
    }

    public void verifyBackpackRemoved() {

        int count =
                context.getDriver()
                        .findElements(backpackName)
                        .size();

        Assert.assertEquals(count, 0);
    }

    public void verifyThreeProductsDisplayed() {

        int count =
                context.getDriver()
                        .findElements(cartItems)
                        .size();

        Assert.assertEquals(count, 3);
    }

    public void verifyCheckoutInformationPage() {

        String actual =
                context.getDriver()
                        .findElement(checkoutInformation)
                        .getText();

        Assert.assertEquals(actual, "Checkout: Your Information");
    }

}