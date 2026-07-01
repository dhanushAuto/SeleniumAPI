package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Utility class for screenshot operations
 */
public class ScreenshotUtils {

    private static final String SCREENSHOTS_DIR = "screenshots/";

    public ScreenshotUtils() {
        createScreenshotDirectory();
    }

    private void createScreenshotDirectory() {
        File directory = new File(SCREENSHOTS_DIR);
        if (!directory.exists()) {
            directory.mkdirs();
        }
    }

    public String takeScreenshot(WebDriver driver, String testName) {
        try {
            TakesScreenshot screenshot = (TakesScreenshot) driver;
            File srcFile = screenshot.getScreenshotAs(OutputType.FILE);
            
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
            String fileName = testName + "_" + timestamp + ".png";
            String filePath = SCREENSHOTS_DIR + fileName;
            
            File destFile = new File(filePath);
            Files.copy(srcFile.toPath(), destFile.toPath());
            
            return filePath;
        } catch (IOException e) {
            throw new RuntimeException("Error taking screenshot: " + e.getMessage());
        }
    }

    public byte[] takeScreenshotAsBytes(WebDriver driver) {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        return screenshot.getScreenshotAs(OutputType.BYTES);
    }

    public File takeScreenshotAsFile(WebDriver driver) {
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        return screenshot.getScreenshotAs(OutputType.FILE);
    }

    public String takeScreenshot(WebDriver driver) {
        return takeScreenshot(driver, "screenshot");
    }
}

