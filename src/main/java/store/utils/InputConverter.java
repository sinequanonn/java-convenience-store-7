package store.utils;

import store.exception.ErrorMessage;

import java.util.ArrayList;
import java.util.List;

public class InputConverter {
    private static final String DELIMITER_COLON = ";";
    public static int convertStrToInt(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUMBER_FORMAT.getMessage());
        }
    }

    public static List<String> convertStrToList(String input) {
        List<String> items = new ArrayList<>();
        String[] split = input.split(DELIMITER_COLON);
        for (String itemStr : split) {
            int length = itemStr.length();
            items.add(itemStr.substring(1, length - 1).trim());
        }
        return items;
    }
}
