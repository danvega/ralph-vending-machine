package dev.danvega;

public enum MenuOption {
    VIEW_PRODUCTS(1, "View Products"),
    INSERT_MONEY(2, "Insert Money"),
    PURCHASE(3, "Purchase Product"),
    CHECK_BALANCE(4, "Check Balance"),
    GET_CHANGE(5, "Get Change"),
    EXIT(6, "Exit");

    private final int number;
    private final String description;

    MenuOption(int number, String description) {
        this.number = number;
        this.description = description;
    }

    public int getNumber() {
        return number;
    }

    public String getDescription() {
        return description;
    }

    public static MenuOption fromNumber(int number) {
        for (MenuOption option : MenuOption.values()) {
            if (option.number == number) {
                return option;
            }
        }
        return null;
    }
}
