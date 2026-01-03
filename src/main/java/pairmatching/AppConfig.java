package pairmatching;

import pairmatching.controller.PairMatchingController;
import pairmatching.service.PairMatchingService;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

public class AppConfig {
    private InputView inputView;
    private OutputView outputView;
    private PairMatchingController pairMatchingController;
    private PairMatchingService pairMatchingService;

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

    public PairMatchingService pairMatchingService() {
        if (pairMatchingService == null) {
            pairMatchingService = new PairMatchingService();
        }
        return pairMatchingService;
    }

    public PairMatchingController pairMatchingController() {
        if (pairMatchingController == null) {
            pairMatchingController = new PairMatchingController(inputView(), outputView(), pairMatchingService());
        }
        return pairMatchingController;
    }
}
