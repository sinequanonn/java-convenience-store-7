package store.utils;

import store.exception.ErrorMessage;

public class Validator {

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
}
