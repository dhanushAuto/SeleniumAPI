package actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * Utility class for frame operations
 */
public class FrameUtils {

    private WebDriver driver;

    public FrameUtils(WebDriver driver) {
        this.driver = driver;
    }

    public void switchToFrameByIndex(int index) {
        driver.switchTo().frame(index);
    }

    public void switchToFrameByName(String frameName) {
        driver.switchTo().frame(frameName);
    }

    public void switchToFrameByElement(WebElement frameElement) {
        driver.switchTo().frame(frameElement);
    }

    public void switchToParentFrame() {
        driver.switchTo().parentFrame();
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    public int getFrameCount() {
        Object result = ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return window.frames.length;");
        return result != null ? Integer.parseInt(result.toString()) : 0;
    }

    public void switchToNestedFrame(int... frameIndices) {
        for (int index : frameIndices) {
            driver.switchTo().frame(index);
        }
    }
}

