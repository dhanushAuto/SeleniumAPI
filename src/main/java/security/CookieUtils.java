package security;

import org.openqa.selenium.WebDriver;

/**
 * Utility class for cookie operations
 */
public class CookieUtils {

    private WebDriver driver;

    public CookieUtils(WebDriver driver) {
        this.driver = driver;
    }

    public void addCookie(String name, String value) {
        driver.manage().addCookie(new org.openqa.selenium.Cookie(name, value));
    }

    public void addCookie(String name, String value, String domain, String path, java.util.Date expiry) {
        driver.manage().addCookie(new org.openqa.selenium.Cookie(name, value, domain, path, expiry));
    }

    public String getCookieValue(String cookieName) {
        org.openqa.selenium.Cookie cookie = driver.manage().getCookieNamed(cookieName);
        return cookie != null ? cookie.getValue() : null;
    }

    public void deleteCookie(String cookieName) {
        driver.manage().deleteCookie(driver.manage().getCookieNamed(cookieName));
    }

    public void deleteAllCookies() {
        driver.manage().deleteAllCookies();
    }

    public int getCookieCount() {
        return driver.manage().getCookies().size();
    }

    public boolean isCookieExists(String cookieName) {
        return driver.manage().getCookieNamed(cookieName) != null;
    }

    public void printAllCookies() {
        driver.manage().getCookies().forEach(cookie ->
            System.out.println("Cookie: " + cookie.getName() + " = " + cookie.getValue())
        );
    }
}

