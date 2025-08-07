package prolevexman.pages.order;

import org.openqa.selenium.WebDriver;
import prolevexman.pages.base.BasePage;

import static prolevexman.locators.Locators.OrderClientDataPage.*;

public class OrderClientDataPage extends BasePage {

    public OrderClientDataPage(WebDriver driver) {
        super(driver);
    }

    public OrderClientDataPage fillName(String name) {
        fillField(ORDER_CLIENT_NAME, name);
        return this;
    }

    public OrderClientDataPage fillSurname(String surname) {
        fillField(ORDER_CLIENT_SURNAME, surname);
        return this;
    }

    public OrderClientDataPage fillAddress(String address) {
        fillField(ORDER_CLIENT_ADDRESS, address);
        return this;
    }

    public OrderClientDataPage fillPhone(String phone) {
        fillField(ORDER_CLIENT_PHONE, phone);
        return this;
    }

    public OrderClientDataPage ChooseMetro(int index) {
        clickElementWithCheck(ORDER_CLIENT_METRO);
        scrollToListItem(ORDER_CLIENT_METRO_LIST, index);
        clickListItem(ORDER_CLIENT_METRO_LIST, index);
        return this;
    }

    public OrderClientDataPage ChooseMetroByTyping(String metro) {
        clickElementWithCheck(ORDER_CLIENT_METRO);
        fillField(ORDER_CLIENT_METRO, metro);
        pressEnter(ORDER_CLIENT_METRO);
        return this;
    }

    public OrderClientDataPage clickProceedButton() {
        clickElementWithCheck(PROCEED_BUTTON);
        return this;
    }

    public boolean isOrderFormVisible() {
        return isVisible(ORDER_FORM);
    }






}
