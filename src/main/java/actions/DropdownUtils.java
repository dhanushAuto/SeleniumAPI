package actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

/**
 * Utility class for dropdown operations
 */
public class DropdownUtils {

    private WebDriver driver;

    public DropdownUtils(WebDriver driver) {
        this.driver = driver;
    }

    public void selectByValue(WebElement element, String value) {
        new Select(element).selectByValue(value);
    }

    public void selectByVisibleText(WebElement element, String text) {
        new Select(element).selectByVisibleText(text);
    }

    public void selectByIndex(WebElement element, int index) {
        new Select(element).selectByIndex(index);
    }

    public void deselectByValue(WebElement element, String value) {
        new Select(element).deselectByValue(value);
    }

    public void deselectByVisibleText(WebElement element, String text) {
        new Select(element).deselectByVisibleText(text);
    }

    public void deselectByIndex(WebElement element, int index) {
        new Select(element).deselectByIndex(index);
    }

    public void deselectAll(WebElement element) {
        new Select(element).deselectAll();
    }

    public String getSelectedOption(WebElement element) {
        return new Select(element).getFirstSelectedOption().getText();
    }

    public int getSelectOptionsCount(WebElement element) {
        return new Select(element).getOptions().size();
    }

    public boolean isMultipleSelect(WebElement element) {
        return new Select(element).isMultiple();
    }
}

