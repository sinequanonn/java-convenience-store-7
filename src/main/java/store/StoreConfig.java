package store;

import store.controller.StoreController;
import store.io.FileReader;
import store.service.StoreService;
import store.view.InputView;
import store.view.OutputView;

public class StoreConfig {
    private InputView inputView;
    private OutputView outputView;
    private StoreService storeService;
    private StoreController storeController;
    private FileReader fileReader;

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

    private FileReader fileReader() {
        if (fileReader == null) {
            fileReader = new FileReader();
        }
        return fileReader;
    }

    public StoreController storeController() {
        if (storeController == null) {
            storeController = new StoreController(inputView(), outputView(), storeService(), fileReader());
        }
        return storeController;
    }
}
