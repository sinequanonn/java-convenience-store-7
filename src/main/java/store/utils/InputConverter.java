package store.utils;

import store.exception.ErrorMessage;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class InputConverter {
    public static int convertStringToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(ErrorMessage.INVALID.getMessage());
        }
    }

    public static LocalDate convertStringToLocalDate(String input) {
        try {
            return LocalDate.parse(input);
        } catch (DateTimeParseException exception) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_LOCAL_DATE_FORMAT.getMessage());
        }
    }
}
