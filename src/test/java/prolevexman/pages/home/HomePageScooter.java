package prolevexman.pages.home;

import org.openqa.selenium.WebDriver;
import prolevexman.pages.base.BasePage;

import static prolevexman.locators.Locators.HomePage.*;

public class HomePageScooter extends BasePage {

    private static final String URL = "https://qa-scooter.praktikum-services.ru/";

    public HomePageScooter(WebDriver driver) {
        super(driver);
    }

    public HomePageScooter openHomePage() {
        openPage(URL);
        return this;
    }

    public HomePageScooter clickOrderButtonMiddle() {
        scrollTo(ORDER_BUTTON_MIDDLE);
        clickElementWithCheck(ORDER_BUTTON_MIDDLE);
        return this;
    }

    public HomePageScooter openFaqElement(int index) {
        scrollTo(FAQ_BLOCK);
        clickListItem(FAQ_ITEMS, index);
        return this;
    }

    public String getFaqAnswerText(int index) {
        return getNonEmptyListItemText(FAQ_ANSWERS, index);
    }

}
