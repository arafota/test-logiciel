package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.logoutPage;
import org.junit.Assert;

public class LogoutStep {

    private WebDriver driver = base.testbase.getDriver();
    private logoutPage logout = new logoutPage(driver);

    @When("the user clicks on the logout button")
    public void the_user_clicks_on_the_logout_button() {
        logout.clickLogoutButton();
    }

    @Then("the user should see a logout success message")
    public void the_user_should_see_a_logout_success_message() {
        // Vérifie que l'utilisateur est bien redirigé vers la page login
        Assert.assertTrue(logout.isAtLoginPage());
    }
}
