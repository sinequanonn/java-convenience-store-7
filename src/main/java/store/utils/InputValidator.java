package store.utils;

import store.exception.ErrorMessage;

public class InputValidator {
    public static void validateVMInputMoney(int money) {
        if (money % 10 != 0) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_VM_MONEY.getMessage());
        }
    }
}
