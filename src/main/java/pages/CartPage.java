package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Locators page cart
    By removeBackpack = By.id("remove-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");

    // Remove depuis le panier
    public void removeBackpack() {
        WebElement removeButton = wait.until(ExpectedConditions.elementToBeClickable(removeBackpack));
        removeButton.click();
    }

    // Lire le nombre d’items dans le badge
    public String getCartCount() {
        try {
            WebElement badge =
                    wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            return badge.getText();
        } catch (Exception e) {
            return "0"; // si badge n'existe pas
        }
    }
}
