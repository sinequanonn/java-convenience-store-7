package store.controller;

import store.domain.*;
import store.exception.ErrorMessage;
import store.io.FileReader;
import store.service.StoreService;
import store.utils.InputConverter;
import store.view.InputView;
import store.view.OutputView;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class StoreController {
    private final InputView inputView;
    private final OutputView outputView;
    private final StoreService storeService;
    private final FileReader fileReader;

    public StoreController(InputView inputView, OutputView outputView, StoreService storeService, FileReader fileReader) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.storeService = storeService;
        this.fileReader = fileReader;
    }

    public void run() {
        // 프로모션 정보 불러오기
        Promotions promotions = storeService.initiatePromotion(fileReader.readPromotionFile());
        // 편의점 초기화
        Store store = storeService.initiateStore(fileReader.readProductFile());

        outputView.printWelcomeStoreMessage();
        outputView.printProductsStatus(store);

        //구매할 상품 목록 가져오기
        Map<String, Integer> purchaseProductList = inputPurchaseProducts(store);
        Map<String, Integer> purchasedPromotionProducts = new HashMap<>();
        Map<String, Integer> purchasedProducts = new HashMap<>();


        for (String productName : purchaseProductList.keySet()) {
            Integer quantity = purchaseProductList.get(productName);
            if (storeService.isPromotionAvailable(promotions, store, productName)) {
                // 프로모션 적용이 가능하다!
                //1. 먼저 프로모션 상품으로만 구매가 가능한지 확인
                // -> 가능할 때 수량이 딱 맞는지, 개수가 부족한지 확인
                //2.
                PromotionProduct promotionProduct = store.findPromotionProductByName(productName);
                int stock = promotionProduct.getQuantity();

                if (quantity <= stock) {
                    if (promotions.isApplied(productName, quantity)) {
                        continue;
                    }
                }
            }
        }
    }

    private Map<String, Integer> inputPurchaseProducts(Store store) {
        return execute(() -> {
            String input = inputView.inputPurchaseProducts();
            Map<String, Integer> purchaseProducts = InputConverter.convertStringToPurchaseProducts(input);
            validateIfBuyProduct(store, purchaseProducts);

            return purchaseProducts;
        });
    }

    private static void validateIfBuyProduct(Store store, Map<String, Integer> purchaseProducts) {
        for (String name : purchaseProducts.keySet()) {
            if (!store.existProducts(name)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_PRODUCT.getMessage());
            }
            if (!store.canBuyProduct(name, purchaseProducts.get(name))) {
                throw new IllegalArgumentException(ErrorMessage.OUT_OF_STOCK.getMessage());
            }
        }
    }


    private <T> T execute(Supplier<T> supplier) {
        while (true) {
            try {
                return supplier.get();
            } catch (IllegalArgumentException exception) {
                outputView.printError(exception.getMessage());
            }
        }
    }
}
