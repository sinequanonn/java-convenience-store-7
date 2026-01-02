package store;

import store.controller.StoreController;
import store.service.StoreService;
import store.view.InputView;
import store.view.OutputView;

public class StoreConfig {
    private InputView inputView;
    private OutputView outputView;
    private StoreService storeService;
    private StoreController storeController;

    private InputView inputView() {
        if (inputView == null) {
            inputView = new InputView();
        }
        return inputView;
    }

    private OutputView outputView() {
        if (outputView == null) {
            outputView = new OutputView();
        }
        return outputView;
    }

    private StoreService storeService() {
        if (storeService == null) {
            storeService = new StoreService();
        }
        return storeService;
    }

    public StoreController storeController() {
        if (storeController == null) {
            storeController = new StoreController(inputView(), outputView(), storeService());
        }
        return storeController;
    }
}
