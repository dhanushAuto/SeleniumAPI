package security;

import org.openqa.selenium.WebDriver;

/**
 * Utility class for network operations
 */
public class NetworkUtils {

    private WebDriver driver;

    public NetworkUtils(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToURL(String url) {
        driver.navigate().to(url);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void goBack() {
        driver.navigate().back();
    }

    public void goForward() {
        driver.navigate().forward();
    }

    public String getCurrentURL() {
        return driver.getCurrentUrl();
    }

    public String getPageSource() {
        return driver.getPageSource();
    }

    public boolean isURLReachable(String url) {
        try {
            java.net.URL u = new java.net.URL(url);
            java.net.HttpURLConnection connection = (java.net.HttpURLConnection) u.openConnection();
            connection.setRequestMethod("HEAD");
            int responseCode = connection.getResponseCode();
            return responseCode >= 200 && responseCode < 400;
        } catch (Exception e) {
            return false;
        }
    }

    public void setNetworkTimeout(long timeoutInSeconds) {
        driver.manage().timeouts().pageLoadTimeout(java.time.Duration.ofSeconds(timeoutInSeconds));
    }
}

