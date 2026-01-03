package subway.controller;

import subway.domain.menu.MainMenu;
import subway.exception.ErrorMessage;
import subway.service.SubwayService;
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
                //TODO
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

    private String inputMainSelection() {
        return execute(() -> {
            String input = inputView.inputMainSelection();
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
