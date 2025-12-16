package ExtentReport;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ScreenshotUtil {

    public static String takeScreenshot(WebDriver driver, String screenshotName) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            String directoryPath = System.getProperty("user.dir") + "/target/screenshots/";
            String filePath = directoryPath + screenshotName + ".png";

            // Créer dossier screenshots si pas encore créé
            Files.createDirectories(new File(directoryPath).toPath());

            Files.copy(src.toPath(), new File(filePath).toPath());

            return filePath;

        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
