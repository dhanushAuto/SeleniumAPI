package base;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import driver.DriverManager;
import driver.BrowserType;

/**
 * Base test class for all test cases
 * Handles driver setup and teardown
 */
public class BaseTest {

    protected DriverManager driverManager;

    @BeforeMethod
    public void setUp() {
        driverManager = new DriverManager(BrowserType.CHROME);
        driverManager.initializeDriver();
    }

    @AfterMethod
    public void tearDown() {
        if (driverManager != null) {
            driverManager.quitDriver();
        }
    }

    public DriverManager getDriverManager() {
        return driverManager;
    }
}

