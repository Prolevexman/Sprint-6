package prolevexman.pages.header;

import org.openqa.selenium.WebDriver;
import prolevexman.pages.base.BasePage;

import static prolevexman.locators.Locators.Header.ORDER_BUTTON_HEADER;

public class Header extends BasePage {

    private static final String URL = "https://qa-scooter.praktikum-services.ru/";

    public Header(WebDriver driver) {
        super(driver);
    }

    public Header clickOrderButtonHeader() {
        clickElementWithCheck(ORDER_BUTTON_HEADER);
        return this;
    }


}
