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
            }
            if (selection.equals(MainMenu.THIRD)) {
                // TODO - 페어초기화
            }
        } while (!selection.equals(MainMenu.QUIT));
    }

    private void executePairMatchingProcess() {
        Pair pair = inputPairMatchingInfo();
        if (pairMatchingService.checkExistPair(pair)) {
            //매칭 정보가 있습니다. 다시 매칭 하시겠습니까? 로 가야 함
            Answer answer = inputReMatchPair();
            if (answer.equals(Answer.NO)) {
                return;
            }
            // 기존 삭제해야 됨? 덮어쓰기?
        }
        // 넘기면 페어 매칭를 진행해야 함
        // TODO - 일단 페어 매칭 시스템을 만들어야 함
        pairMatchCrews(pair);
        List<PairCrew> pairCrews = pairMatchingService.findMatchingCrewByPair(pair);
        outputView.printPairResultMessage();
        outputView.printPairMatchingResult(pairCrews);
    }

    private void pairMatchCrews(Pair pair) {
        int count = 0;
        while (true) {
            try {
                List<String> shuffledNames = pairMatchingService.shuffleNames(pair);
                pairMatchingService.pairMatch(pair, shuffledNames);
                break;
            } catch (IllegalArgumentException exception) {
                count += 1;
            }
            if (count == 3) {
                outputView.printError(ErrorMessage.MATCH_ERROR.getMessage());
                break;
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
