package actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.JavascriptExecutor;

/**
 * Utility class for JavaScript operations
 */
public class JavaScriptUtils {

    private WebDriver driver;
    private JavascriptExecutor jsExecutor;

    public JavaScriptUtils(WebDriver driver) {
        this.driver = driver;
        this.jsExecutor = (JavascriptExecutor) driver;
    }

    public Object executeScript(String script, Object... args) {
        return jsExecutor.executeScript(script, args);
    }

    public Object executeAsyncScript(String script, Object... args) {
        return jsExecutor.executeAsyncScript(script, args);
    }

    public void scrollToElement(org.openqa.selenium.WebElement element) {
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    public void scrollToTop() {
        jsExecutor.executeScript("window.scrollTo(0, 0);");
    }

    public void scrollToBottom() {
        jsExecutor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    public void scrollByPixels(int pixels) {
        jsExecutor.executeScript("window.scrollBy(0, " + pixels + ");");
    }

    public void highlightElement(org.openqa.selenium.WebElement element) {
        jsExecutor.executeScript("arguments[0].style.border='3px solid red';", element);
    }

    public void removeHighlight(org.openqa.selenium.WebElement element) {
        jsExecutor.executeScript("arguments[0].style.border='';", element);
    }

    public String getPageTitle() {
        return (String) jsExecutor.executeScript("return document.title;");
    }

    public String getCurrentURL() {
        return (String) jsExecutor.executeScript("return window.location.href;");
    }

    public void setPageTitle(String title) {
        jsExecutor.executeScript("document.title = '" + title + "';");
    }

    public void clickElementByJS(org.openqa.selenium.WebElement element) {
        jsExecutor.executeScript("arguments[0].click();", element);
    }

    public void sendKeysUsingJS(org.openqa.selenium.WebElement element, String text) {
        jsExecutor.executeScript("arguments[0].value = '" + text + "';", element);
    }
}

