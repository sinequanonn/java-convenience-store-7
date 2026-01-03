package subway.controller;

import subway.domain.menu.LineMenu;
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
                executeLineManager();
            }
            if (select.equals(MainMenu.THIRD.getOrder())) {
                //TODO - 구간 관리
            }
            if (select.equals(MainMenu.FOURTH.getOrder())) {
                //TODO - 지하철 노선도 출력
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
                subwayService.createStation(inputCreateStationName());
                outputView.printSuccessCreateStationMessage();
                break;
            }
            if (stationSelection.equals(StationMenu.SECOND.getOrder())) {
                // TODO - 역 삭제
                subwayService.deleteStation(inputDeleteStationName());
            }
            if (stationSelection.equals(StationMenu.THIRD.getOrder())) {
                // TODO - 역 조회
            }
        } while (!stationSelection.equals(StationMenu.BACK.getOrder()));
    }

    private void executeLineManager() {
        String lineSelection;
        do {
            outputView.printLineMenu();
            lineSelection = inputLineSelection();
            if (lineSelection.equals(LineMenu.FIRST.getOrder())) {
                String lineName = inputCreateLineName();
                String firstStationName = inputLineFirstStationName();
                String lastStationName = inputLineLastStationName(firstStationName);
                subwayService.createLine(lineName, firstStationName, lastStationName);
                outputView.printSuccessCreateLineMessage();
                break;
            }
            if (lineSelection.equals(LineMenu.SECOND.getOrder())) {
                //TODO - 노선 삭제
            }
            if (lineSelection.equals(LineMenu.THIRD.getOrder())) {
                //TODO - 노선 조회
            }
        } while (!lineSelection.equals(LineMenu.BACK.getOrder()));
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

    private String inputDeleteStationName() {
        return execute(() -> {
            String input = inputView.inputStationName();
            Validator.validateInputStationName(input);
            subwayService.checkDeleteStationAvailable(input);

            return input;
        });
    }

    private String inputCreateStationName() {
        return execute(() -> {
            String input = inputView.inputStationName();
            Validator.validateInputStationName(input);
            subwayService.checkDuplicatedStation(input);

            return input;
        });
    }

    private String inputCreateLineName() {
        return execute(() -> {
            String input = inputView.inputLineName();
            Validator.validateInputLineName(input);
            subwayService.checkDuplicatedLine(input);

            return input;
        });
    }

    private String inputLineSelection() {
        return execute(() -> {
            String input = inputView.inputMenuSelection();
            if (!LineMenu.contains(input)) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_MENU_SELECTION.getMessage());
            }
            return input;
        });
    }

    private String inputLineFirstStationName() {
        return execute(() -> {
            String input = inputView.inputLineFirstStationName();
            if (!subwayService.existStation(input)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_STATION.getMessage());
            }
            return input;
        });
    }

    private String inputLineLastStationName(String firstName) {
        return execute(() -> {
            String input = inputView.inputLineLastStationName();
            if (!subwayService.existStation(input)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_STATION.getMessage());
            }
            if (input.equals(firstName)) {
                throw new IllegalArgumentException(ErrorMessage.ALREADY_EXIST_IN_LINE.getMessage());
            }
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
}
