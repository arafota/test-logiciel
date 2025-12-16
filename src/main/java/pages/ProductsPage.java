package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ TRI DES PRODUITS
    public void selectSortOption(String value) {
        WebElement sortDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("product_sort_container")
                )
        );
        new Select(sortDropdown).selectByValue(value);
    }

    // ✅ AJOUT BACKPACK AU PANIER
    public void addBackpackToCart() {
        WebElement backpackBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("add-to-cart-sauce-labs-backpack")
                )
        );
        backpackBtn.click();
    }

    // ✅ ALLER AU PANIER
    public void goToCart() {
        WebElement cartIcon = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.className("shopping_cart_link")
                )
        );
        cartIcon.click();
    }

    // ✅ RÉCUPÉRER LES NOMS DES PRODUITS
    public List<String> getProductNames() {
        List<WebElement> products = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.className("inventory_item_name")
                )
        );
        return products.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    // ✅ CLIQUER SUR ABOUT DANS LE MENU
    public void clickAbout() {
        // Ouvre le menu si nécessaire
        WebElement menuBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("react-burger-menu-btn")
                )
        );
        menuBtn.click();

        // Clique sur le lien "About"
        WebElement aboutLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("about_sidebar_link")
                )
        );
        aboutLink.click();
    }


}
