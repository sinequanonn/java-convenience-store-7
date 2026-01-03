package subway;

import subway.controller.SubwayController;
import subway.domain.Line;
import subway.domain.LineRepository;
import subway.domain.Station;
import subway.domain.StationRepository;
import subway.service.SubwayService;
import subway.view.InputView;
import subway.view.OutputView;

import java.util.List;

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

    public void initiateData() {
        initStations();
        initLines();
    }

    private static void initStations() {
        List<String> names = List.of("교대역", "강남역", "역삼역", "남부터미널역", "양재역", "양재시민의숲역", "매봉역");
        for (String name : names) {
            StationRepository.addStation(new Station(name));
        }
    }

    private static void initLines() {
        Line line1 = new Line("2호선");
        line1.addSection("교대역");
        line1.addSection("강남역");
        line1.addSection("역삼역");

        Line line2 = new Line("3호선");
        line2.addSection("교대역");
        line2.addSection("남부터미널역");
        line2.addSection("양재역");
        line2.addSection("매봉역");

        Line line3 = new Line("신분당선");
        line3.addSection("강남역");
        line3.addSection("양재역");
        line3.addSection("양재시민의숲역");

        LineRepository.addLine(line1);
        LineRepository.addLine(line2);
        LineRepository.addLine(line3);
    }
}
