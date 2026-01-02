package store.controller;

import store.domain.*;
import store.io.FileReader;
import store.service.StoreService;
import store.view.InputView;
import store.view.OutputView;

import java.util.List;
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
        List<Product> products = store.getProducts();
        for (Product product : products) {
            System.out.println("product = " + product.getName() + " " + product.getPrice() + " " +product.getQuantity());
        }
        List<PromotionProduct> promotionProducts = store.getPromotionProducts();
        for (PromotionProduct promotionProduct : promotionProducts) {
            System.out.println("promotionProduct = " + promotionProduct.getName() + " " + promotionProduct.getPrice() + " " + promotionProduct.getQuantity() + " " + promotionProduct.getPromotionName());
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
