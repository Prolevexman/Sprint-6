package prolevexman.locators;

import org.openqa.selenium.By;
import prolevexman.enums.OrderRentalType;

public class Locators {

    public static class HomePage {
        public static final By ORDER_BUTTON_MIDDLE = By.xpath(".//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM']");
        public static final By FAQ_BLOCK = By.xpath(".//Div[@class = 'Home_FAQ__3uVm4']");
        public static final By FAQ_ITEMS = By.xpath(".//div[@data-accordion-component = 'AccordionItemButton']");
        public static final By FAQ_ANSWERS = By.xpath(".//div[@data-accordion-component = 'AccordionItemPanel']//p");
    }

    public static class Header {
        public static final By ORDER_BUTTON_HEADER = By.xpath(".//div[@class='Header_Nav__AGCXC']//button[@class='Button_Button__ra12g']");
    }

    public static class OrderClientDataPage {
        public static final By ORDER_CLIENT_NAME = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN' and @placeholder='* Имя']");
        public static final By ORDER_CLIENT_SURNAME = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN' and @placeholder='* Фамилия']");
        public static final By ORDER_CLIENT_ADDRESS = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN' and @placeholder='* Адрес: куда привезти заказ']");
        public static final By ORDER_CLIENT_METRO_LIST = By.xpath(".//li[@class='select-search__row']");
        public static final By ORDER_CLIENT_METRO = By.xpath(".//input[@class='select-search__input' and @placeholder='* Станция метро']");
        public static final By ORDER_CLIENT_PHONE = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN' and @placeholder='* Телефон: на него позвонит курьер']");
        public static final By PROCEED_BUTTON = By.xpath(".//button[@class='Button_Button__ra12g Button_Middle__1CSJM']");
        public static final By ORDER_FORM = By.xpath(".//div[@class='Order_Content__bmtHS']");
    }

    public static class OrderDeliveryDataPage {
        public static final By ORDER_DELIVERY_DATE_FIELD = By.xpath(".//div[@class='react-datepicker__input-container']/input[@class = 'Input_Input__1iN_Z Input_Responsible__1jDKN']");
        public static final By ORDER_RENTAL_PERIOD = By.xpath(".//div[@class='Dropdown-placeholder']");
        public static final By ORDER_SCOOTER_COLOR_BLACK = By.xpath(".//input[@id='black']");
        public static final By ORDER_SCOOTER_COLOR_GREY = By.xpath(".//input[@id='grey']");
        public static final By ORDER_COMMENT = By.xpath(".//input[@class = 'Input_Input__1iN_Z Input_Responsible__1jDKN']");
        public static final By ORDER_RENTAL_PERIOD_TYPE1 = By.xpath(".//div[@class='Dropdown-option'][1]");
        public static final By ORDER_RENTAL_PERIOD_TYPE2 = By.xpath(".//div[@class='Dropdown-option'][2]");
        public static final By ORDER_RENTAL_PERIOD_TYPE3 = By.xpath(".//div[@class='Dropdown-option'][3]");
        public static final By ORDER_RENTAL_PERIOD_TYPE4 = By.xpath(".//div[@class='Dropdown-option'][4]");
        public static final By ORDER_RENTAL_PERIOD_TYPE5 = By.xpath(".//div[@class='Dropdown-option'][5]");
        public static final By ORDER_RENTAL_PERIOD_TYPE6 = By.xpath(".//div[@class='Dropdown-option'][6]");
        public static final By ORDER_RENTAL_PERIOD_TYPE7 = By.xpath(".//div[@class='Dropdown-option'][7]");
        public static final By ORDER_BUTTON = By.xpath(".//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM']");
        public static final By RETURN_BUTTON = By.xpath(".//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM Button_Inverted__3IF-i']");
        public static final By ORDER_MODAL = By.xpath(".//div[@class = 'Order_ModalHeader__3FDaJ']");
        public static final By MODAL_YES_BUTTON = By.xpath(".//div[@class='Order_Modal__YZ-d3']//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM']");
        public static final By MODAL_NO_BUTTON = By.xpath(".//div[@class='Order_Modal__YZ-d3']//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM Button_Inverted__3IF-i']");
        public static final By MODAL_CONFIRMATION = By.xpath(".//div[@class='Order_ModalHeader__3FDaJ' and text()='Заказ оформлен']");

        public static By getDateLocator(String day) {
            return  By.xpath(String.format(".//.//div[contains(@class, 'react-datepicker__day') and text()='%s']", day));
        }

        public static By getColorLocator(int testIndex) {
            return (testIndex % 2 == 0) ? ORDER_SCOOTER_COLOR_BLACK : ORDER_SCOOTER_COLOR_GREY;
        }

        public static By getRentalLocator(String rentalDescription) {
            return OrderRentalType.getRentalTypeFromDescription(rentalDescription).getLocator();
        }

    }



}
