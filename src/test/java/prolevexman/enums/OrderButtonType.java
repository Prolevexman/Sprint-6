package prolevexman.enums;

public enum OrderButtonType {
    HEADER("кнопка заказа сверху"),
    MIDDLE("кнопка заказа снизу");

    private final String buttonDescription;

    OrderButtonType(String buttonDescription) {
        this.buttonDescription = buttonDescription;
    }

    public String getButtonDescription() {
        return buttonDescription;
    }

    public static OrderButtonType getButtonTypeFromDescription(String buttonDescription) {
        for (OrderButtonType type : OrderButtonType.values()) {
            if (type.getButtonDescription().equalsIgnoreCase(buttonDescription)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Неизвестная кнопка: " + buttonDescription);
    }
}
