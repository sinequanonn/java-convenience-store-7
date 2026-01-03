package subway.controller;

import subway.domain.Line;
import subway.domain.menu.LineMenu;
import subway.domain.menu.MainMenu;
import subway.domain.menu.SectionMenu;
import subway.domain.menu.StationMenu;
import subway.exception.ErrorMessage;
import subway.service.SubwayService;
import subway.utils.InputConverter;
import subway.utils.Validator;
import subway.view.InputView;
import subway.view.OutputView;

import java.util.List;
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
                executeSectionManager();
            }
            if (select.equals(MainMenu.FOURTH.getOrder())) {
                executeSubwayMapPrinter();
            }
        } while (!select.equals(MainMenu.QUIT.getOrder()));
    }

    private void executeSubwayMapPrinter() {
        List<Line> lines = subwayService.findAllLines();
        outputView.printSubwayMapMessage();
        for (Line line : lines) {
            outputView.printLineName(line.getName());
            outputView.printLineSections(line.getStations());
        }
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
                //역 삭제
                subwayService.deleteStation(inputDeleteStationName());
                outputView.printSuccessDeleteStationMessage();
                break;
            }
            if (stationSelection.equals(StationMenu.THIRD.getOrder())) {
                List<String> stationNames = subwayService.findAllStationNames();
                outputView.printStationStatus(stationNames);
                break;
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
                String lineName = inputDeleteLineName();
                subwayService.deleteLine(lineName);
                outputView.printSuccessDeleteLineMessage();
                break;
            }
            if (lineSelection.equals(LineMenu.THIRD.getOrder())) {
                List<String> names = subwayService.findAllLineNames();
                outputView.printLineStatus(names);
                break;
            }
        } while (!lineSelection.equals(LineMenu.BACK.getOrder()));
    }

    private void executeSectionManager() {
        String sectionSelection;
        do {
            outputView.printSectionMenu();
            sectionSelection = inputSectionSelection();
            if (sectionSelection.equals(SectionMenu.FIRST.getOrder())) {
                String lineName = inputLineNameForRegisterSection();
                String stationName = inputStationNameForRegisterSection(lineName);
                int order = inputOrderForRegisterSection(lineName);
                subwayService.addSection(lineName, stationName, order);
                outputView.printSuccessRegisterSection();
                break;
            }
            if (sectionSelection.equals(SectionMenu.SECOND.getOrder())) {
                // TODO - 구간 삭제
                String lineName = inputDeleteSectionLineName();
                String stationsName = inputDeleteSectionStationName(lineName);
                subwayService.deleteSection(lineName, stationsName);
                outputView.printSuccessDeleteSectionMessage();
                break;
            }

        } while (!sectionSelection.equals(SectionMenu.BACK.getOrder()));
    }

    private String inputDeleteSectionLineName() {
        return execute(() -> {
            String lineName = inputView.inputDeleteSectionLineName();
            if (!subwayService.existLine(lineName)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_LINE.getMessage());
            }
            Validator.validateLineLength(subwayService.getSectionSize(lineName));
            return lineName;
        });
    }

    private String inputDeleteSectionStationName(String lineName) {
        return execute(() -> {
            String stationName = inputView.inputDeleteSectionStationName();
            if (!subwayService.checkExistStationInLine(lineName, stationName)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_STATION.getMessage());
            }
            return stationName;
        });
    }

    private String inputDeleteLineName() {
        return execute(() -> {
            String input = inputView.inputDeleteLineName();
            if (!subwayService.existLine(input)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_LINE.getMessage());
            }
            return input;
        });
    }

    private int inputOrderForRegisterSection(String lineName) {
        return execute(() -> {
            int order = InputConverter.convertStrToInt(inputView.inputOrderForRegisterSection());
            Validator.validateOrderRange(order);
            if (!subwayService.checkValidLineOrder(lineName, order)) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_ORDER_RANGE.getMessage());
            }
            return order;
        });
    }

    private String inputStationNameForRegisterSection(String lineName) {
        return execute(() -> {
            String stationName = inputView.inputStationNameForRegisterSection();
            if (!subwayService.existStation(stationName)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_LINE.getMessage());
            }
            if (subwayService.checkExistStationInLine(lineName, stationName)) {
                throw new IllegalArgumentException(ErrorMessage.ALREADY_EXIST_IN_LINE.getMessage());
            }
            return stationName;
        });
    }

    private String inputLineNameForRegisterSection() {
        return execute(() -> {
            String lineName = inputView.inputLineNameForRegisterSection();
            if (!subwayService.existLine(lineName)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_LINE.getMessage());
            }
            return lineName;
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

    private String inputDeleteStationName() {
        return execute(() -> {
            String input = inputView.inputDeleteStation();
            Validator.validateInputStationName(input);
            if (!subwayService.checkDuplicatedStation(input)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUND_STATION.getMessage());
            }
            if (subwayService.checkRegisteredInLine(input)) {
                throw new IllegalArgumentException(ErrorMessage.REGISTERED_IN_LINE.getMessage());
            }

            return input;
        });
    }

    private String inputCreateStationName() {
        return execute(() -> {
            String input = inputView.inputStationName();
            Validator.validateInputStationName(input);
            if (subwayService.checkDuplicatedStation(input)) {
                throw new IllegalArgumentException(ErrorMessage.DUPLICATED_STATION_NAME.getMessage());
            }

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

    private String inputSectionSelection() {
        return execute(() -> {
            String input = inputView.inputMenuSelection();
            if (!SectionMenu.contains(input)) {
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
