package base;

import java.io.File;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testbase {

    private static WebDriver driver;
    private static WebDriverWait wait;

    public static void setUp() {
        if (driver == null) {
            WebDriverManager.chromedriver().setup();

            // Configure Chrome options to disable password save popup
            org.openqa.selenium.chrome.ChromeOptions options = new org.openqa.selenium.chrome.ChromeOptions();
            options.addArguments("--disable-save-password-bubble");
            options.addArguments("--disable-blink-features=AutomationControlled");
            options.addArguments("--disable-features=PasswordManager");
            options.addArguments("--disable-password-manager-reauthentication");

            java.util.Map<String, Object> prefs = new java.util.HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            prefs.put("profile.default_content_setting_values.notifications", 2);
            options.setExperimentalOption("prefs", prefs);
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
            wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        }
    }

    public static void tearDown() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

    public static WebDriver getDriver() {
        return driver;
    }

    public static String captureScreenshot(String scenarioName) {
        try {
            TakesScreenshot screenshotDriver = (TakesScreenshot) driver;
            File screenshotFile = screenshotDriver.getScreenshotAs(OutputType.FILE);

            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd-HHmmss");
            String timestamp = dateFormat.format(new Date());
            String filePath = "target/screenshots/" + scenarioName + "_" + timestamp + ".png";

            File destFile = new File(filePath);
            FileUtils.copyFile(screenshotFile, destFile);

            System.out.println("Screenshot saved to: " + destFile.getAbsolutePath());
            return destFile.getAbsolutePath();
        } catch (Exception e) {
            System.out.println("Error capturing screenshot: " + e.getMessage());
            return "";
        }

    }
    // Getter pour WebDriverWait
    public static WebDriverWait getWait() {
        return wait;
    }

    // Méthode utilitaire pour attendre qu'un élément soit visible
    public static void waitForVisibility(org.openqa.selenium.By locator) {
        getWait().until(org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Méthode utilitaire pour attendre qu'un élément soit cliquable
    public static void waitForClickable(org.openqa.selenium.By locator) {
        getWait().until(org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable(locator));
    }

}