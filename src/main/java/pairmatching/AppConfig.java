package pairmatching;

import pairmatching.controller.PairMatchingController;
import pairmatching.domain.Course;
import pairmatching.domain.CrewRepository;
import pairmatching.io.FileReaderService;
import pairmatching.service.PairMatchingService;
import pairmatching.utils.InputConverter;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

import java.util.List;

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

    public void initCrews() {
        String backendCrew = FileReaderService.readBackendCrew().getFirst();
        String frontendCrew = FileReaderService.readFrontedCrew().getFirst();

        List<String> backendCrewNames = InputConverter.convertStrToList(backendCrew);
        List<String> frontendCrewNames = InputConverter.convertStrToList(frontendCrew);
        CrewRepository.addCrews(Course.BACKEND, backendCrewNames);
        CrewRepository.addCrews(Course.FRONTEND, frontendCrewNames);
    }
}
