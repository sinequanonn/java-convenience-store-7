package store.utils;

import store.exception.ErrorMessage;

public class InputConverter {
    public int convertStringToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
        }
    }
}
