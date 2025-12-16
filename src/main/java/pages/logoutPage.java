package pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class logoutPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Constructor
    public logoutPage(WebDriver driver) {
        if (driver == null) throw new IllegalArgumentException("Driver cannot be null");
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Open burger menu (required before logout)
    public void openMenu() {
        WebElement menuBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn"))
        );
        menuBtn.click();
    }

    // Click logout button
    public void clickLogoutButton() {
        openMenu(); // ouvrir le menu avant de cliquer sur logout
        WebElement logoutBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link"))
        );
        logoutBtn.click();
    }

    // Vérifier si l'utilisateur est bien redirigé vers la page login
    public boolean isAtLoginPage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("login-button"))
        ).isDisplayed();
    }
}
