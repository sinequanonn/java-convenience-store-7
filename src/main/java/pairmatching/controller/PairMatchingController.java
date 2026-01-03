package pairmatching.controller;

import pairmatching.domain.*;
import pairmatching.exception.ErrorMessage;
import pairmatching.service.PairMatchingService;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

import java.util.function.Supplier;

public class PairMatchingController {
    private final InputView inputView;
    private final OutputView outputView;
    private final PairMatchingService pairMatchingService;

    public PairMatchingController(InputView inputView, OutputView outputView, PairMatchingService pairMatchingService) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.pairMatchingService = pairMatchingService;
    }

    public void run() {
        MainMenu selection;
        do {
            selection = inputMainSelection();
            if (selection.equals(MainMenu.FIRST)) {
                // TODO - 페어매칭
            }
            if (selection.equals(MainMenu.SECOND)) {
                // TODO - 페어조회
            }
            if (selection.equals(MainMenu.THIRD)) {
                // TODO - 페어초기화
            }
        } while (!selection.equals(MainMenu.QUIT));
    }

    private MainMenu inputMainSelection() {
        return execute(() -> {
            String input = inputView.inputMainSelection();
            if (!MainMenu.contains(input)) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_MAIN_MENU.getMessage());
            }
            return MainMenu.of(input);
        });
    }

    private <T> T execute(Supplier<T> inputSupplier) {
        while (true) {
            try {
                return inputSupplier.get();
            } catch (IllegalArgumentException exception) {
                outputView.printError(exception.getMessage());
            }
        }
    }
}
