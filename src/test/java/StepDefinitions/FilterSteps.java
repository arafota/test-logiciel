package StepDefinitions;

import io.cucumber.java.en.*;
import pages.loginPage;
import pages.ProductsPage;
import base.testbase;


import java.util.List;

import static org.junit.Assert.assertEquals;

public class FilterSteps {

    loginPage loginPage;
    ProductsPage productsPage;

    @Given("Je suis connecté avec des identifiants valides")
    public void loginValide() {

        // 🔥 OBLIGATOIRE : initialiser WebDriver
        testbase.setUp();

        // Création des pages APRÈS l'initialisation du driver
        loginPage = new loginPage(testbase.getDriver());
        productsPage = new ProductsPage(testbase.getDriver());

        testbase.getDriver().get("https://www.saucedemo.com/");
        loginPage.login("standard_user", "secret_sauce");

        // Pause visuelle
        try { Thread.sleep(1500); } catch (Exception ignored) {}
    }

    @When("Je filtre les produits par {string}")
    public void jeFiltreLesProduitsPar(String filterOption) {

        String value = switch (filterOption) {
            case "Name (A to Z)" -> "az";
            case "Name (Z to A)" -> "za";
            case "Price (low to high)" -> "lohi";
            case "Price (high to low)" -> "hilo";
            default -> throw new IllegalArgumentException("Filtre inconnu : " + filterOption);
        };

        productsPage.selectSortOption(value);

        // Pause pour VOIR le filtrage tourner
        try { Thread.sleep(2000); } catch (Exception ignored) {}
    }

    @Then("Les produits doivent être triés par nom de A à Z")
    public void produitsTriesAZ() {

        List<String> names = productsPage.getProductNames();
        List<String> sorted = names.stream().sorted().toList();

        assertEquals(sorted, names);
    }
}
