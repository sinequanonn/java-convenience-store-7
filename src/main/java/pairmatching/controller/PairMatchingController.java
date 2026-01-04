package pairmatching.controller;

import pairmatching.domain.*;
import pairmatching.exception.ErrorMessage;
import pairmatching.service.PairMatchingService;
import pairmatching.view.InputView;
import pairmatching.view.OutputView;

import java.util.List;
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
                outputView.printPairMatchingInfo();
                executePairMatchingProcess();
            }
            if (selection.equals(MainMenu.SECOND)) {
                // TODO - 페어조회
                outputView.printPairMatchingInfo();
                executePrintPairMatchingStatus();
            }
            if (selection.equals(MainMenu.THIRD)) {
                executeResetPairMatching();
            }
        } while (!selection.equals(MainMenu.QUIT));
    }

    private void executeResetPairMatching() {
        pairMatchingService.resetPairMatching();
        outputView.printResetMessage();
    }

    private void executePairMatchingProcess() {
        Pair pair = inputPairMatchingInfo();
        if (pairMatchingService.checkExistPair(pair)) {
            //매칭 정보가 있습니다. 다시 매칭 하시겠습니까? 로 가야 함
            Answer answer = inputReMatchPair();
            if (answer.equals(Answer.NO)) {
                executePairMatchingProcess();
                return;
            }
            // TODO - 예라고 하면 기존에 페어 매칭 삭제 해야함.?
        }
        if (pairMatchCrews(pair)) {
            printPairMatchingResult(pair);
        }
    }

    private void executePrintPairMatchingStatus() {
        Pair pair = inputPairMatchingInfoStatus();
        printPairMatchingResult(pair);
    }

    private void printPairMatchingResult(Pair pair) {
        List<PairCrew> pairCrews = pairMatchingService.findMatchingCrewByPair(pair);
        outputView.printPairResultMessage();
        outputView.printPairMatchingResult(pairCrews);
    }

    private boolean pairMatchCrews(Pair pair) {
        int count = 0;
        while (true) {
            try {
                List<String> shuffledNames = pairMatchingService.shuffleNames(pair);
                pairMatchingService.pairMatch(pair, shuffledNames);
                return true;
            } catch (IllegalArgumentException exception) {
                count += 1;
            }
            if (count == 3) {
                outputView.printError(ErrorMessage.MATCH_ERROR.getMessage());
                return false;
            }
        }
    }

    private Answer inputReMatchPair() {
        return execute(() -> {
            String input = inputView.inputReMatchPair();
            if (!Answer.contains(input)) {
                throw new IllegalArgumentException(ErrorMessage.INVALID_INPUT.getMessage());
            }
            return Answer.of(input);
        });
    }

    private Pair inputPairMatchingInfo() {
        // 이름 검증까지만 하자
        return execute(() -> {
            String input = inputView.inputPairMatchingInfo();

            return pairMatchingService.createPair(input);
        });
    }

    private Pair inputPairMatchingInfoStatus() {
        return execute(() -> {
            String input = inputView.inputPairMatchingInfo();
            Pair pair = pairMatchingService.createPair(input);
            if (!pairMatchingService.checkExistPair(pair)) {
                throw new IllegalArgumentException(ErrorMessage.NOT_FOUNT_MATCH.getMessage());
            }
            return pair;
        });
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
