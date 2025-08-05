package prolevexman.pages.base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

import static java.time.Duration.ofSeconds;
import static org.junit.jupiter.api.Assertions.assertTrue;

public abstract class BasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    protected WebDriver getDriver() {
        return driver;
    }

    protected WebDriverWait getWait() {
        return wait;
    }

    protected void clickButtonWithCheck(By locator) {
        WebElement button = getWait().until(ExpectedConditions.elementToBeClickable(locator));
        assertTrue(button.isEnabled(), "Кнопка должна быть активной");
        button.click();
    }

    protected void fillField(By locator, String text) {
        WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(locator));
        inputField.clear();
        inputField.sendKeys(text);
    }

    protected void waitForVisible(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected String getText(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
    }

    protected String getNonEmptyText(By locator) {
        return wait.until(driver -> {
            String text = driver.findElement(locator).getText();
            return (text != null && !text.trim().isEmpty()) ? text : null;
        });
    }

    protected void scrollToListItem(By locator, int index) {
        List<WebElement> elements = driver.findElements(locator);
        if (index >= 0 && index < elements.size()) {
            WebElement element = elements.get(index);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        } else {
            throw new IllegalArgumentException(String.format("Элемента с индексом %d нет. Всего элементов: %d", index, elements.size()));
        }
    }
}
