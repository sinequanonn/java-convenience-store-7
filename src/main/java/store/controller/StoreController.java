package store.controller;

import store.domain.*;
import store.exception.ErrorMessage;
import store.io.FileReader;
import store.service.StoreService;
import store.utils.InputConverter;
import store.view.InputView;
import store.view.OutputView;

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

        Map<String, Integer> purchaseProduct = inputPurchaseProducts(store);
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
            if (!store.existProduct(name)) {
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
