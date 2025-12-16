package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class loginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public loginPage(WebDriver driver) {
        if (driver == null) throw new IllegalArgumentException("Driver cannot be null");
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open SauceDemo login page
    public void openLoginPage() {
        driver.get("https://www.saucedemo.com/");
    }

    // Enter username
    public void enterUsername(String username) {
        WebElement usernameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("user-name"))
        );
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    // Enter password
    public void enterPassword(String password) {
        WebElement passwordInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("password"))
        );
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    // Click login button
    public void submitLogin() {
        WebElement loginBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("login-button"))
        );
        loginBtn.click();
    }

    // Get error message (for invalid login)
    public String getErrorMessage() {
        WebElement errorMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("div.error-message-container h3")
                )
        );
        return errorMsg.getText();
    }
    // Action complète de login
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        submitLogin();
    }


}
