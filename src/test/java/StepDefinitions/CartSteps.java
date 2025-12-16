package StepDefinitions;

import base.testbase;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import pages.ProductsPage;
import pages.CartPage;

import static org.junit.Assert.assertEquals;

public class CartSteps {

    ProductsPage productsPage;
    CartPage cartPage;

    @Before
    public void setUp() {
        testbase.setUp();
        productsPage = new ProductsPage(testbase.getDriver());
        cartPage = new CartPage(testbase.getDriver());
    }

    @After
    public void tearDown() {
        testbase.tearDown();
    }


    @Given("I am logged in with standard user")
    public void login() {
        testbase.getDriver().get("https://www.saucedemo.com/");
        testbase.getDriver().findElement(By.id("user-name")).sendKeys("standard_user");
        testbase.getDriver().findElement(By.id("password")).sendKeys("secret_sauce");
        testbase.getDriver().findElement(By.id("login-button")).click();
    }

    @When("I add the backpack to the cart")
    public void addToCart() {
        productsPage.addBackpackToCart();
    }

    @Then("The cart should contain 1 item")
    public void verifyCartCount() {
        productsPage.goToCart();
        assertEquals("1", cartPage.getCartCount());
    }

    @When("I remove the backpack from the cart")
    public void removeFromCart() {
        productsPage.goToCart();
        cartPage.removeBackpack();
    }

    @Then("The cart should be empty")
    public void verifyCartEmpty() {
        assertEquals("0", cartPage.getCartCount());
    }
}
