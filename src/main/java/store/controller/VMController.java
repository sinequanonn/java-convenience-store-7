package store.controller;

import store.service.VMService;
import store.view.InputView;
import store.view.OutputView;

public class VMController {
    private final InputView inputView;
    private final OutputView outputView;
    private final VMService vmService;

    public VMController(InputView inputView, OutputView outputView, VMService vmService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.vmService = vmService;
    }

    public void run() {

    }
}
