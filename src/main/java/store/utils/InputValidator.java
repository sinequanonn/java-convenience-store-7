package store.utils;

import store.exception.ErrorMessage;

public class InputValidator {
    public static void validateVMInputMoney(int money) {
        if (money % 10 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_VM_MONEY.getMessage());
        }
    }

    public static void validateItemMoney(int money) {
        if (money % 10 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ITEM_MONEY.getMessage());
        }

        if (money < 100) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ITEM_MONEY_RANGE.getMessage());
        }
    }

    public static void validateItemAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_AMOUNT_RANGE.getMessage());
        }
    }

    public static void validateUserMoney(int userMoney) {
        if (userMoney <= 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_USER_MONEY_RANGE.getMessage());
        }

        if (userMoney % 10 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_USER_MONEY.getMessage());
        }
    }
}
