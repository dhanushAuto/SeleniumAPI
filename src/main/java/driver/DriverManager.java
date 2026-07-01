package driver;

import org.openqa.selenium.WebDriver;

/**
 * Thread-safe driver manager using ThreadLocal
 */
public class DriverManager {

    private static final ThreadLocal<WebDriver> threadLocalDriver = new ThreadLocal<>();
    private BrowserType browserType;

    public DriverManager(BrowserType browserType) {
        this.browserType = browserType;
    }

    public void initializeDriver() {
        if (threadLocalDriver.get() == null) {
            WebDriver driver = DriverFactory.createDriver(browserType);
            threadLocalDriver.set(driver);
        }
    }

    public WebDriver getDriver() {
        return threadLocalDriver.get();
    }

    public void quitDriver() {
        WebDriver driver = threadLocalDriver.get();
        if (driver != null) {
            driver.quit();
            threadLocalDriver.remove();
        }
    }
}

