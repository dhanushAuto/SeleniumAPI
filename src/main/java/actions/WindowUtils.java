package actions;

import org.openqa.selenium.WebDriver;

/**
 * Utility class for window operations
 */
public class WindowUtils {

    private WebDriver driver;

    public WindowUtils(WebDriver driver) {
        this.driver = driver;
    }

    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    public void minimizeWindow() {
        driver.manage().window().minimize();
    }

    public void switchToWindow(String windowHandle) {
        driver.switchTo().window(windowHandle);
    }

    public void switchToLastWindow() {
        String lastHandle = driver.getWindowHandles().stream().reduce((first, last) -> last).orElse(null);
        if (lastHandle != null) {
            driver.switchTo().window(lastHandle);
        }
    }

    public void closeCurrentWindow() {
        driver.close();
    }

    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }

    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }

    public void setWindowSize(int width, int height) {
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(width, height));
    }

    public int getWindowWidth() {
        return driver.manage().window().getSize().width;
    }

    public int getWindowHeight() {
        return driver.manage().window().getSize().height;
    }

    public void setWindowPosition(int x, int y) {
        driver.manage().window().setPosition(new org.openqa.selenium.Point(x, y));
    }
}

