package pages;

import driverInstance.PageContext;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductPage {

    PageContext context;

    public ProductPage(PageContext context) {
        this.context = context;
    }

    // Page Title
    private By lblProducts = By.xpath("//span[text()='Products']");

    // Products
    private By lstProducts = By.className("inventory_item");
    private By lstProductNames = By.className("inventory_item_name");
    private By lstProductPrices = By.className("inventory_item_price");

    // Add To Cart Buttons
    private By btnBackpack = By.id("add-to-cart-sauce-labs-backpack");
    private By btnBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
    private By btnJacket = By.id("add-to-cart-sauce-labs-fleece-jacket");

    // Remove Button
    private By btnRemoveBackpack = By.id("remove-sauce-labs-backpack");

    // Cart
    private By cartBadge = By.className("shopping_cart_badge");

    // Product Details
    private By lnkBackpack = By.id("item_4_title_link");
    private By productName = By.className("inventory_details_name");
    private By productPrice = By.className("inventory_details_price");
    private By productDescription = By.className("inventory_details_desc");

    // Sort
    private By sortDropdown = By.className("product_sort_container");

    // Menu & Logout
    private By btnMenu = By.id("react-burger-menu-btn");
    private By lnkLogout = By.id("logout_sidebar_link");

    // =============================

    public void verifyProductPage() {

        Assert.assertEquals(
                context.getDriver().findElement(lblProducts).getText(),
                "Products"
        );
    }

    public void verifyProductCount() {

        List<WebElement> products =
                context.getDriver().findElements(lstProducts);

        Assert.assertEquals(products.size(),6);
    }

    public void verifyProductNames() {

        List<WebElement> names =
                context.getDriver().findElements(lstProductNames);

        for(WebElement element:names){

            Assert.assertFalse(element.getText().isEmpty());

        }
    }

    public void verifyProductPrices() {

        List<WebElement> prices =
                context.getDriver().findElements(lstProductPrices);

        for(WebElement element:prices){

            Assert.assertTrue(element.getText().contains("$"));

        }
    }

    public void addBackpackToCart(){

        context.getDriver().findElement(btnBackpack).click();
    }

    public void addBikeLightToCart(){

        context.getDriver().findElement(btnBikeLight).click();
    }

    public void addJacketToCart(){

        context.getDriver().findElement(btnJacket).click();
    }

    public void removeBackpackFromCart(){

        context.getDriver().findElement(btnRemoveBackpack).click();
    }

    public void verifyCartBadge(String expected){

        Assert.assertEquals(
                context.getDriver().findElement(cartBadge).getText(),
                expected
        );
    }

    public void verifyCartBadgeDisappear(){

        Assert.assertTrue(
                context.getDriver().findElements(cartBadge).isEmpty()
        );
    }

    public void clickBackpack(){

        context.getDriver().findElement(lnkBackpack).click();
    }

    public void verifyBackpackDetails(){

        Assert.assertTrue(
                context.getDriver().findElement(productName).isDisplayed());

        Assert.assertTrue(
                context.getDriver().findElement(productPrice).isDisplayed());

        Assert.assertTrue(
                context.getDriver().findElement(productDescription).isDisplayed());
    }

    public void sortProduct(String option){

        Select select =
                new Select(context.getDriver().findElement(sortDropdown));

        select.selectByVisibleText(option);
    }

    public void clickMenuButton() {
        context.getDriver().findElement(btnMenu).click();
    }

    public void clickLogoutButton() {
        context.getWait()
                .until(ExpectedConditions.elementToBeClickable(lnkLogout))
                .click();
    }
    // Verify products sorted A to Z
    public void verifyAToZSorting() {

        List<WebElement> products =
                context.getDriver().findElements(lstProductNames);

        List<String> actualList = new ArrayList<>();

        for (WebElement product : products) {

            actualList.add(product.getText());
        }

        List<String> expectedList = new ArrayList<>(actualList);

        Collections.sort(expectedList);

        Assert.assertEquals(actualList, expectedList);
    }

    // Verify products sorted Z to A
    public void verifyZToASorting() {

        List<WebElement> products =
                context.getDriver().findElements(lstProductNames);

        List<String> actualList = new ArrayList<>();

        for (WebElement product : products) {

            actualList.add(product.getText());
        }

        List<String> expectedList = new ArrayList<>(actualList);

        Collections.sort(expectedList);
        Collections.reverse(expectedList);

        Assert.assertEquals(actualList, expectedList);
    }

    // Verify prices Low to High
    public void verifyLowToHighSorting() {

        List<WebElement> prices =
                context.getDriver().findElements(lstProductPrices);

        List<Double> actualPrice = new ArrayList<>();

        for (WebElement price : prices) {

            actualPrice.add(
                    Double.parseDouble(
                            price.getText().replace("$", "")
                    )
            );
        }

        List<Double> expectedPrice = new ArrayList<>(actualPrice);

        Collections.sort(expectedPrice);

        Assert.assertEquals(actualPrice, expectedPrice);
    }

    // Verify prices High to Low
    public void verifyHighToLowSorting() {

        List<WebElement> prices =
                context.getDriver().findElements(lstProductPrices);

        List<Double> actualPrice = new ArrayList<>();

        for (WebElement price : prices) {

            actualPrice.add(
                    Double.parseDouble(
                            price.getText().replace("$", "")
                    )
            );
        }

        List<Double> expectedPrice = new ArrayList<>(actualPrice);

        Collections.sort(expectedPrice);
        Collections.reverse(expectedPrice);

        Assert.assertEquals(actualPrice, expectedPrice);
    }

    // Verify selected sort option
    public void verifySelectedSortOption(String expectedOption) {

        Select select =
                new Select(context.getDriver().findElement(sortDropdown));

        String actualOption =
                select.getFirstSelectedOption().getText();

        Assert.assertEquals(actualOption, expectedOption);
    }

    // Verify all sorting options
    public void verifyAllSortingOptions() {

        Select select =
                new Select(context.getDriver().findElement(sortDropdown));

        List<WebElement> options = select.getOptions();

        Assert.assertEquals(options.size(), 4);

        Assert.assertEquals(options.get(0).getText(), "Name (A to Z)");
        Assert.assertEquals(options.get(1).getText(), "Name (Z to A)");
        Assert.assertEquals(options.get(2).getText(), "Price (low to high)");
        Assert.assertEquals(options.get(3).getText(), "Price (high to low)");
    }

    // Menu Navigation
    private By menuPanel = By.className("bm-menu-wrap");
    private By lnkAllItems = By.id("inventory_sidebar_link");
    private By lnkAbout = By.id("about_sidebar_link");
    private By lnkResetAppState = By.id("reset_sidebar_link");
    private By btnLogin = By.id("login-button");

    public void verifyMenuPanelDisplayed() {
        Assert.assertTrue(
                context.getDriver().findElement(menuPanel).isDisplayed());
    }

    public void clickAllItems() {
        context.getDriver().findElement(lnkAllItems).click();
    }

    public void clickAbout() {
        context.getDriver().findElement(lnkAbout).click();
    }

    public void verifySauceLabsPage() {
        Assert.assertEquals(
                context.getDriver().getCurrentUrl(),
                "https://saucelabs.com/");
    }

    public void clickResetAppState() {
        context.getDriver().findElement(lnkResetAppState).click();
    }

    public void verifyLoginPageDisplayed() {
        Assert.assertTrue(
                context.getDriver().findElement(btnLogin).isDisplayed());
    }

    public void browserBack() {
        context.getDriver().navigate().back();
    }

    public void browserRefresh() {
        context.getDriver().navigate().refresh();
    }

    public void browserForward() {
        context.getDriver().navigate().forward();
    }

}