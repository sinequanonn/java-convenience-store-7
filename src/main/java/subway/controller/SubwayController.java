package subway.controller;

import subway.domain.menu.MainMenu;
import subway.domain.menu.StationMenu;
import subway.exception.ErrorMessage;
import subway.service.SubwayService;
import subway.utils.Validator;
import subway.view.InputView;
import subway.view.OutputView;

import java.util.function.Supplier;

public class SubwayController {
    private final InputView inputView;
    private final OutputView outputView;
    private final SubwayService subwayService;

    public SubwayController(InputView inputView, OutputView outputView, SubwayService subwayService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.subwayService = subwayService;
    }

    public void run() {
        String select;
        do {
            outputView.printMainMenu();
            select = inputMainSelection();
            if (select.equals(MainMenu.FIRST.getOrder())) {
                executeStationManager();
            }
            if (select.equals(MainMenu.SECOND.getOrder())) {
                //TODO
            }
            if (select.equals(MainMenu.THIRD.getOrder())) {
                //TODO
            }
            if (select.equals(MainMenu.FOURTH.getOrder())) {
                //TODO
            }
        } while (!select.equals(MainMenu.QUIT.getOrder()));
    }

    private void executeStationManager() {
        String stationSelection;
        do {
            outputView.printStationMenu();
            stationSelection = inputStationSelection();
            if (stationSelection.equals(StationMenu.FIRST.getOrder())) {
                // 역 등록
                subwayService.createStation(inputStationName());
                outputView.printSuccessCreateStationMessage();
                break;
            }
            if (stationSelection.equals(StationMenu.SECOND.getOrder())) {
                // TODO
            }
            if (stationSelection.equals(StationMenu.THIRD.getOrder())) {
                // TODO
            }
        } while (!stationSelection.equals(StationMenu.BACK.getOrder()));
    }

    private String inputStationName() {
        return execute(() -> {
            String input = inputView.inputStationName();
            Validator.validateInputStationName(input);
            subwayService.checkDuplicatedStation(input);

            return input;
        });
    }

    private String inputStationSelection() {
        return execute(() -> {
            String input = inputView.inputMenuSelection();
            if (!StationMenu.contains(input)) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_MENU_SELECTION.getMessage());
            }
            return input;
        });
    }

    private String inputMainSelection() {
        return execute(() -> {
            String input = inputView.inputMenuSelection();
            if (!MainMenu.contains(input)) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_MENU_SELECTION.getMessage());
            }
            return input;
        });
    }

    private <T> T execute(Supplier<T> input) {
        while (true) {
            try {
                return input.get();
            } catch (IllegalArgumentException exception) {
                outputView.printError(exception.getMessage());
            }
        }

    }
}
