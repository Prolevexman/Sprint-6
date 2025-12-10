package prolevexman.pages.order;

import org.openqa.selenium.WebDriver;
import prolevexman.pages.base.BasePage;

import static prolevexman.locators.Locators.OrderDeliveryDataPage.*;

public class OrderDeliveryDataPage extends BasePage {

    public OrderDeliveryDataPage(WebDriver driver) {
        super(driver);
    }

    public OrderDeliveryDataPage chooseDate(String day) {
        clickElementWithCheck(ORDER_DELIVERY_DATE_FIELD);
        clickElementWithCheck(getDateLocator(day));
        return this;
    }

    public OrderDeliveryDataPage fillRentalData(String rentalDescription) {
        clickElementWithCheck(ORDER_RENTAL_PERIOD);
        clickElementWithCheck(getRentalLocator(rentalDescription));
        return this;
    }

    public OrderDeliveryDataPage chooseColor(int testIndex) {
        clickElementWithCheck(getColorLocator(testIndex));
        return this;
    }

    public OrderDeliveryDataPage fillComment(String text) {
        fillField(ORDER_COMMENT, text);
        return this;
    }

    public OrderDeliveryDataPage clickOrderButton() {
        clickElementWithCheck(ORDER_BUTTON);
        return this;
    }

    public OrderDeliveryDataPage clickYesButton() {
        clickElementWithCheck(MODAL_YES_BUTTON);
        return this;
    }

    public String getOrderConfirmationText() {
        waitForVisible(MODAL_CONFIRMATION);
        return getText(MODAL_CONFIRMATION);

    }

    public boolean isConfirmationModalVisible() {
        return isVisible(MODAL_CONFIRMATION);
    }
}
