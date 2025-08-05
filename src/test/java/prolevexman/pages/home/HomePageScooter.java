package prolevexman.pages.home;

import org.openqa.selenium.WebDriver;
import prolevexman.pages.base.BasePage;

import static prolevexman.locators.Locators.HomePage.*;

public class HomePageScooter extends BasePage {

    public HomePageScooter(WebDriver driver) {
        super(driver);
    }

    public void clickOrderButtonMiddle() {
        clickButtonWithCheck(ORDER_BUTTON_MIDDLE);
    }

    public void openFaqElement(int index) {
        scrollToListItem(FAQ_ITEMS, index);
        clickListItem(FAQ_ITEMS, index);
    }


}
