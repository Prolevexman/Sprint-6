package prolevexman.pages.base;

import org.openqa.selenium.*;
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
    }

    protected WebDriver getDriver() {
        return driver;
    }

    protected WebDriverWait getWait() {
        return wait;
    }

    protected void openPage(String url) {
        driver.get(url);
    }

    protected void clickElementWithCheck(By locator) {
        try {
            WebElement element = getWait().until(ExpectedConditions.elementToBeClickable(locator));
            assertTrue(element.isEnabled(), () -> "Кнопка должна быть активной: " + locator);
            element.click();
        } catch (TimeoutException e) {
            throw new NoSuchElementException("Кнопка не доступна или не найдена: " + locator, e);
        }
    }

    protected void fillField(By locator, String text) {
        try {
            WebElement inputField = wait.until(ExpectedConditions.elementToBeClickable(locator));
            inputField.clear();
            inputField.sendKeys(text);
        } catch (TimeoutException e) {
            throw new NoSuchElementException("Поле для ввода не найдено: " +locator, e);
        }
    }

    protected void waitForVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (TimeoutException e) {
            throw new NoSuchElementException("Элемент не стал видимым: " + locator);
        }
    }

    protected boolean isVisible(By locator) {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    protected String getText(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
        } catch (TimeoutException e) {
            throw new NoSuchElementException("Не получен текст элемента: " +locator);
        }
    }

    protected String getNonEmptyText(By locator) {
        try {
            return wait.until(driver -> {
                String text = driver.findElement(locator).getText();
                return (text != null && !text.trim().isEmpty()) ? text : null;
            });
        } catch (TimeoutException e) {
            throw new NoSuchElementException("Элемент не содержит текст, либо он не пустой: " + locator);
        }
    }

    protected void  scrollTo(By locator) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'start'});", element
        );
    }

    protected WebElement getListItem (By locator, int index) {
        List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        if (index >= 0 && index < elements.size()) {
            return elements.get(index);
        }
        throw new IllegalArgumentException(String.format("Элемента с индексом %d нет или он вне диапазона. Всего элементов: %d", index, elements.size()));
    }

    protected void scrollToListItem(By locator, int index) {
        WebElement element = getListItem(locator, index);
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'start'});", element
            );
    }

    protected void clickListItem(By locator, int index) {
        WebElement element = getListItem(locator, index);
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    protected String getNonEmptyListItemText(By locator, int index) {
        WebElement element = getListItem(locator, index);
        try {
            return wait.until(driver -> {
                String text = element.getText();
                return (text != null && !text.trim().isEmpty()) ? text : null;
            });
        } catch (TimeoutException e) {
            throw new NoSuchElementException("Элемент не содержит текст, либо он не пустой: " + locator);
        }
    }

    protected void pressEnter(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        driver.findElement(locator).sendKeys(Keys.ENTER);
    }

}
