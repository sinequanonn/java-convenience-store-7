package subway;

import subway.controller.SubwayController;
import subway.service.SubwayService;
import subway.view.InputView;
import subway.view.OutputView;

public class AppConfig {
    private InputView inputView;
    private OutputView outputView;
    private SubwayController subwayController;
    private SubwayService subwayService;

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

    public SubwayController subwayController() {
        if (subwayController == null) {
            subwayController = new SubwayController(inputView(), outputView(), subwayService());
        }
        return subwayController;
    }

    private SubwayService subwayService() {
        if (subwayService == null) {
            subwayService = new SubwayService();
        }
        return subwayService;
    }
}
