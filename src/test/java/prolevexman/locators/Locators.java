package prolevexman.locators;

import org.openqa.selenium.By;

public class Locators {

    public static class HomePage {
        public static final By ORDER_BUTTON_MIDDLE = By.xpath(".//button[@class = 'Button_Button__ra12g Button_Middle__1CSJM']");
        public static final By FAQ_BLOCK = By.xpath(".//Div[@class = 'Home_FAQ__3uVm4']");
        public static final By FAQ_ITEMS = By.xpath(".//div[@data-accordion-component = 'AccordionItemButton']");
        public static final By FAQ_ANSWERS = By.xpath(".//div[@data-accordion-component = 'AccordionItemPanel']//p");
    }

}
