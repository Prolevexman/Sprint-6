package prolevexman.utils;

import org.openqa.selenium.WebDriver;
import prolevexman.enums.OrderButtonType;

import prolevexman.pages.header.Header;
import prolevexman.pages.home.HomePageScooter;

public class OrderHelper {
    private final Header header;
    private final HomePageScooter homePageScooter;

    public OrderHelper(WebDriver driver) {
        this.header = new Header(driver);
        this.homePageScooter = new HomePageScooter(driver);
    }

    public void helperClickOrderButton(String buttonDescription) {
        OrderButtonType buttonType = OrderButtonType.getButtonTypeFromDescription(buttonDescription);
        switch (buttonType) {
            case HEADER:
                header.clickOrderButtonHeader();
                break;
            case MIDDLE:
                homePageScooter.clickOrderButtonMiddle();
                break;
            default:
                throw new IllegalArgumentException("Неизвестная кнопка: " + buttonType);
        }
    }
}
