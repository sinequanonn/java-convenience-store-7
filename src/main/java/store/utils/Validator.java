package store.utils;

import store.exception.ErrorMessage;

public class Validator {

    public static void validatePromotion(String[] promotionInfo) {
        if (promotionInfo.length != 5) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_PROMOTION_INFO.getMessage());
        }
    }
}
