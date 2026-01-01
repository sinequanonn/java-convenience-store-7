package store;

import store.controller.VMController;
import store.domain.RandomNumberGenerator;
import store.service.VMService;
import store.view.InputView;
import store.view.OutputView;

public class VMConfig {
    private InputView inputView;
    private OutputView outputView;
    private VMController vmController;
    private VMService vmService;

    public InputView inputView() {
        if (inputView == null) {
            inputView = new InputView();
        }
        return inputView;
    }

    public OutputView outputView() {
        if (outputView == null) {
            outputView = new OutputView();
        }
        return outputView;
    }

    public VMController vmController() {
        if (vmController == null) {
            vmController = new VMController(inputView(), outputView(), vmService());
        }
        return vmController;
    }

    public VMService vmService() {
        if (vmService == null) {
            vmService = new VMService(new RandomNumberGenerator());
        }
        return vmService;
    }
}
