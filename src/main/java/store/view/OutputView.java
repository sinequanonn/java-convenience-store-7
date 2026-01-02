package store.view;

import store.domain.Product;
import store.domain.PromotionProduct;
import store.domain.Store;

import java.util.List;

public class OutputView {
    private static final String WELCOME_MESSAGE = "안녕하세요. w편의점입니다.";
    private static final String PRODUCT_STATUS_MESSAGE = "현재 보유하고 있는 상품입니다.";
    private static final String PROMOTION_PRODUCT_STATUS_FORMAT = "- %s %,d원 %d개 %s\n";
    private static final String PROMOTION_PRODUCT_STATUS_ZERO_FORMAT = "- %s %,d원 재고 없음 %s\n";
    private static final String PRODUCT_STATUS_FORMAT = "- %s %,d원 %d개\n";
    private static final String PRODUCT_STATUS_ZERO_FORMAT = "- %s %,d원 재고 없음\n";

    public void printError(String message) {
        System.out.println(message);
    }

    public void printWelcomeStoreMessage() {
        System.out.println(WELCOME_MESSAGE);
    }

    public void printEmptyLine() {
        System.out.println();
    }

    public void printProductsStatus(Store store) {
        System.out.println(PRODUCT_STATUS_MESSAGE);
        printEmptyLine();
        printProductStatus(store.getProducts());
        printPromotionProductStatus(store.getPromotionProducts());
    }

    private void printProductStatus(List<Product> products) {
        for (Product product : products) {
            if (product.getQuantity() == 0) {
                System.out.printf(PRODUCT_STATUS_ZERO_FORMAT,
                        product.getName(),
                        product.getPrice());
                continue;
            }
            System.out.printf(PRODUCT_STATUS_FORMAT,
                    product.getName(),
                    product.getPrice(),
                    product.getQuantity());
        }
    }

    private void printPromotionProductStatus(List<PromotionProduct> promotionProducts) {
        for (PromotionProduct promotionProduct : promotionProducts) {
            if (promotionProduct.getQuantity() == 0) {
                System.out.printf(PROMOTION_PRODUCT_STATUS_ZERO_FORMAT,
                        promotionProduct.getName(),
                        promotionProduct.getPrice(),
                        promotionProduct.getPromotionName());
                continue;
            }
            System.out.printf(PROMOTION_PRODUCT_STATUS_FORMAT,
                    promotionProduct.getName(),
                    promotionProduct.getPrice(),
                    promotionProduct.getQuantity(),
                    promotionProduct.getPromotionName());
        }
    }
}
