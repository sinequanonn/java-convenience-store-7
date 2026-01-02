package store.utils;

import store.exception.ErrorMessage;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.Map;

public class InputConverter {
    private static final String DELIMITER_COMMA = ",";
    private static final String DELIMITER_HY = "-";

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

    public static Map<String, Integer> convertStringToPurchaseProducts(String input) {
        Map<String, Integer> purchaseProducts = new HashMap<>();
        String[] products = input.split(DELIMITER_COMMA);
        for (String product : products) {
            String trimmedProduct = product.trim();
            Validator.validateProductFormat(trimmedProduct);
            trimmedProduct = trimmedProduct.substring(1, trimmedProduct.length() - 1);
            String[] split = trimmedProduct.split(DELIMITER_HY);
            Validator.validatePurchaseProductFormat(split);
            String name = split[0];
            Integer quantity = convertStringToInt(split[1]);
            purchaseProducts.put(name, quantity);
        }
        return purchaseProducts;
    }
}
