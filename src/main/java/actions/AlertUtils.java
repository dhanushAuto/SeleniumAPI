package actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Alert;

/**
 * Utility class for alert operations
 */
public class AlertUtils {

    private WebDriver driver;

    public AlertUtils(WebDriver driver) {
        this.driver = driver;
    }

    public Alert switchToAlert() {
        return driver.switchTo().alert();
    }

    public void acceptAlert() {
        switchToAlert().accept();
    }

    public void dismissAlert() {
        switchToAlert().dismiss();
    }

    public String getAlertText() {
        return switchToAlert().getText();
    }

    public void sendKeysToAlert(String text) {
        switchToAlert().sendKeys(text);
    }

    public boolean isAlertPresent() {
        try {
            driver.switchTo().alert();
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}

