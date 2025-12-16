package StepDefinitions;

import io.cucumber.java.en.*;
import pages.ProductsPage;
import base.testbase;
import static org.junit.Assert.assertTrue;

public class SidebarSteps {

    ProductsPage productsPage = new ProductsPage(testbase.getDriver());

    @When("Je clique sur About dans le sidebar")
    public void clickAboutSidebar() {
        productsPage.clickAbout();
    }

    @Then("La page About doit s'ouvrir")
    public void verifyAboutPage() {
        String currentUrl = testbase.getDriver().getCurrentUrl();
        assertTrue(currentUrl.contains("saucelabs.com"));
    }
}
