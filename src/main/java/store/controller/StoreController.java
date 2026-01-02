package store.controller;

import store.domain.Promotion;
import store.domain.Promotions;
import store.io.FileReader;
import store.service.StoreService;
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

        Map<String, Promotion> promotionList = promotions.getPromotions();
        for (String s : promotionList.keySet()) {
            System.out.println("s = " + s);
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
