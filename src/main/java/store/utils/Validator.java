package store.utils;

import store.exception.ErrorMessage;

public class Validator {
    private static final String PRODUCT_START_FORMAT = "[";
    private static final String PRODUCT_END_FORMAT = "]";

    public static void validatePromotion(String[] promotionInfo) {
        if (promotionInfo.length != 5) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PROMOTION_INFO.getMessage());
        }
    }

    public static void validateProduct(String[] productInfo) {
        if (productInfo.length != 4) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PRODUCT_INFO.getMessage());
        }
    }

    public static void validateProductFormat(String trimmedProduct) {
        if (!trimmedProduct.startsWith(PRODUCT_START_FORMAT)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PRODUCT_FORMAT.getMessage());
        }
        if (!trimmedProduct.endsWith(PRODUCT_END_FORMAT)) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PRODUCT_FORMAT.getMessage());
        }
    }

    public static void validatePurchaseProductFormat(String[] split) {
        if (split.length != 2) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PRODUCT_FORMAT.getMessage());
        }
    }
}
