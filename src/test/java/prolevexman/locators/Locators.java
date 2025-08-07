package prolevexman.locators;

import org.openqa.selenium.By;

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
        public static final By ORDER_CLIENT_SURNAME = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN' and @placeholder='* Имя']");
        public static final By ORDER_CLIENT_ADDRESS = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN' and @placeholder='* Адрес: куда привезти заказ']");
        public static final By ORDER_CLIENT_METRO_LIST = By.xpath(".//li[@class='select-search__row']");
        public static final By ORDER_CLIENT_METRO = By.xpath(".//input[@class='select-search__input' and @placeholder='* Станция метро']");
        public static final By ORDER_CLIENT_PHONE = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN' and @placeholder='* Телефон: на него позвонит курьер']");
        public static final By PROCEED_BUTTON = By.xpath(".//input[@class='Input_Input__1iN_Z Input_Responsible__1jDKN' and @placeholder='* Телефон: на него позвонит курьер']");
        public static final By ORDER_FORM = By.xpath(".//div[@class='Order_Content__bmtHS']");
    }



}
