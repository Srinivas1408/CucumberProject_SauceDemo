package stepDefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ProductPage;

public class ProductSteps {

    ProductPage productPage;

    public ProductSteps(ProductPage productPage){

        this.productPage=productPage;
    }

    @Then("User verify the product page is displayed")
    public void userVerifyTheProductPageIsDisplayed(){

        productPage.verifyProductPage();
    }

    @Then("User verify six products are displayed")
    public void userVerifySixProductsAreDisplayed(){

        productPage.verifyProductCount();
    }

    @Then("User verify all product names are displayed")
    public void userVerifyAllProductNamesAreDisplayed(){

        productPage.verifyProductNames();
    }

    @Then("User verify all product prices are displayed")
    public void userVerifyAllProductPricesAreDisplayed(){

        productPage.verifyProductPrices();
    }

    @When("User adds Backpack to cart")
    public void userAddsBackpackToCart(){

        productPage.addBackpackToCart();
    }

    @And("User adds Bike Light to cart")
    public void userAddsBikeLightToCart(){

        productPage.addBikeLightToCart();
    }

    @And("User adds Jacket to cart")
    public void userAddsJacketToCart(){

        productPage.addJacketToCart();
    }

    @When("User removes Backpack from cart")
    public void userRemovesBackpackFromCart(){

        productPage.removeBackpackFromCart();
    }

    @Then("Cart badge should display {string}")
    public void cartBadgeShouldDisplay(String count){

        productPage.verifyCartBadge(count);
    }

    @Then("Cart badge should disappear")
    public void cartBadgeShouldDisappear(){

        productPage.verifyCartBadgeDisappear();
    }

    @When("User clicks Backpack")
    public void userClicksBackpack(){

        productPage.clickBackpack();
    }

    @Then("User verify Backpack product details")
    public void userVerifyBackpackProductDetails(){

        productPage.verifyBackpackDetails();
    }

    @When("User sorts products by {string}")
    public void userSortsProductsBy(String option){

        productPage.sortProduct(option);
    }

    @Then("User verify products are sorted in ascending order")
    public void userVerifyProductsAreSortedInAscendingOrder(){

        // Will implement in Module 2 Advanced
    }

    @Then("User verify products are sorted in descending order")
    public void userVerifyProductsAreSortedInDescendingOrder(){

        // Will implement in Module 2 Advanced
    }

    @Then("User verify products are sorted by low to high price")
    public void userVerifyProductsAreSortedByLowToHighPrice(){

        // Will implement in Module 2 Advanced
    }

    @Then("User verify products are sorted by high to low price")
    public void userVerifyProductsAreSortedByHighToLowPrice(){

        // Will implement in Module 2 Advanced
    }
    @When("User selects {string} from the sort dropdown")
    public void userSelectsFromTheSortDropdown(String option) {

        productPage.sortProduct(option);
    }

    @Then("User verify products are sorted from A to Z")
    public void userVerifyProductsAreSortedFromAToZ() {

        productPage.verifyAToZSorting();
    }

    @Then("User verify products are sorted from Z to A")
    public void userVerifyProductsAreSortedFromZToA() {

        productPage.verifyZToASorting();
    }

    @Then("User verify products are sorted from Low to High price")
    public void userVerifyProductsAreSortedFromLowToHighPrice() {

        productPage.verifyLowToHighSorting();
    }

    @Then("User verify products are sorted from High to Low price")
    public void userVerifyProductsAreSortedFromHighToLowPrice() {

        productPage.verifyHighToLowSorting();
    }

    @Then("User verify selected sort option is {string}")
    public void userVerifySelectedSortOptionIs(String expectedOption) {

        productPage.verifySelectedSortOption(expectedOption);
    }

    @Then("User verify sort dropdown contains all sorting options")
    public void userVerifySortDropdownContainsAllSortingOptions() {

        productPage.verifyAllSortingOptions();
    }

    @Then("User verify menu panel is displayed")
    public void userVerifyMenuPanelIsDisplayed() {

        productPage.verifyMenuPanelDisplayed();
    }

    @And("User clicks All Items")
    public void userClicksAllItems() {

        productPage.clickAllItems();
    }

    @And("User clicks About")
    public void userClicksAbout() {

        productPage.clickAbout();
    }

    @Then("User verify Sauce Labs page is opened")
    public void userVerifySauceLabsPageIsOpened() {

        productPage.verifySauceLabsPage();
    }

    @And("User clicks Reset App State")
    public void userClicksResetAppState() {

        productPage.clickResetAppState();
    }

    @Then("User should navigate to the login page")
    public void userShouldNavigateToTheLoginPage() {

        productPage.verifyLoginPageDisplayed();
    }

    @When("User clicks browser back button")
    public void userClicksBrowserBackButton() {

        productPage.browserBack();
    }

    @When("User refreshes the browser")
    public void userRefreshesTheBrowser() {

        productPage.browserRefresh();
    }

    @When("User clicks browser forward button")
    public void userClicksBrowserForwardButton() {

        productPage.browserForward();
    }

}