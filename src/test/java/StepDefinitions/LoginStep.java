package StepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import pages.loginPage;
import org.junit.Assert;

public class LoginStep {

    private WebDriver driver = base.testbase.getDriver();
    private loginPage login = new loginPage(driver);

    @Given("the user is on the login page")
    public void the_user_is_on_the_login_page() {
        login.openLoginPage();
    }

    @When("the user enters a username as {string}")
    public void the_user_enters_a_username_as(String username) {
        login.enterUsername(username);
    }

    @When("the user enters a password as {string}")
    public void the_user_enters_a_password_as(String password) {
        login.enterPassword(password);
    }

    @When("clicks on the login button")
    public void clicks_on_the_login_button() {
        login.submitLogin();
    }

    @Then("the user should see a successful login message")
    public void the_user_should_see_a_successful_login_message() {
        // Vérifie que l'URL contient inventory, ce qui signifie que le login a réussi
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Then("the user should see a login failure message")
    public void the_user_should_see_a_login_failure_message() {
        String errorMsg = login.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("Username and password do not match") ||
                errorMsg.contains("Epic sadface")); // couvre différents messages d'erreur
    }
}
