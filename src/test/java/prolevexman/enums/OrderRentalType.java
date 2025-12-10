package prolevexman.enums;

import org.openqa.selenium.By;

import static prolevexman.locators.Locators.OrderDeliveryDataPage.*;

public enum OrderRentalType {
    TYPE1("сутки", ORDER_RENTAL_PERIOD_TYPE1),
    TYPE2("двое суток", ORDER_RENTAL_PERIOD_TYPE2),
    TYPE3("трое суток", ORDER_RENTAL_PERIOD_TYPE3),
    TYPE4("четверо суток", ORDER_RENTAL_PERIOD_TYPE4),
    TYPE5("пятеро суток", ORDER_RENTAL_PERIOD_TYPE5),
    TYPE6("шестеро суток", ORDER_RENTAL_PERIOD_TYPE6),
    TYPE7("семеро суток", ORDER_RENTAL_PERIOD_TYPE7);

    private final String rentalDescription;
    private final By locator;

    OrderRentalType(String rentalDescription, By locator) {
        this.rentalDescription = rentalDescription;
        this.locator = locator;
    }

    public String getRentalDescription() {
        return rentalDescription;
    }

    public By getLocator(){
        return locator;
    }

    public static OrderRentalType getRentalTypeFromDescription(String rentalDescription) {
        for (OrderRentalType type : OrderRentalType.values()) {
            if (type.getRentalDescription().equalsIgnoreCase(rentalDescription)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Несуществующий срок аренды: " + rentalDescription);
    }
}
