package subway.service;

import subway.domain.Line;
import subway.domain.LineRepository;
import subway.domain.Station;
import subway.domain.StationRepository;
import subway.exception.ErrorMessage;

import java.util.ArrayList;
import java.util.List;

public class SubwayService {

    public void createStation(String name) {
        Station station = new Station(name);
        StationRepository.addStation(station);
    }

    public void createLine(String lineName, String firstStation, String lastStation) {
        Line line = new Line(lineName);
        line.createSection(firstStation, lastStation);
        LineRepository.addLine(line);
    }

    public boolean existStation(String stationName) {
        return StationRepository.isContain(stationName);
    }

    public boolean existLine(String lineName) {
        return LineRepository.isContain(lineName);
    }

    public boolean checkDuplicatedStation(String input) {
        return StationRepository.isContain(input);
    }

    public void deleteStation(String name) {
        StationRepository.deleteStation(name);
    }

    public void checkDuplicatedLine(String lineName) {
        if (LineRepository.isContain(lineName)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_STATION_NAME.getMessage());
        }
    }

    public void addSection(String lineName, String stationName, int order) {
        Line line = LineRepository.findByName(lineName);
        line.addSection(stationName, order);
    }

    public boolean checkValidLineOrder(String lineName, int order) {
        Line line = LineRepository.findByName(lineName);
        return line.isValidOrder(order);
    }

    public boolean checkExistStationInLine(String lineName, String stationName) {
        Line line = LineRepository.findByName(lineName);
        return line.existStation(stationName);
    }

    public List<Line> findAllLines() {
        return LineRepository.findAll();
    }

    public List<String> findAllStationNames() {
        List<Station> stations = StationRepository.findAll();
        List<String> names = new ArrayList<>();
        for (Station station : stations) {
            names.add(station.getName());
        }
        return names;
    }

    public List<String> findAllLineNames() {
        List<Line> lines = LineRepository.findAll();
        List<String> names = new ArrayList<>();
        for (Line line : lines) {
            names.add(line.getName());
        }
        return names;
    }

    public boolean checkRegisteredInLine(String stationName) {
        List<Line> lines = LineRepository.findAll();
        for (Line line : lines) {
            return line.existStation(stationName);
        }
        return false;
    }

    public void deleteLine(String lineName) {
        LineRepository.deleteLineByName(lineName);
    }

    public int getSectionSize(String lineName) {
        Line line = LineRepository.findByName(lineName);
        return line.getSectionSize();
    }

    public void deleteSection(String lineName, String stationsName) {
        Line line = LineRepository.findByName(lineName);
        line.deleteStation(stationsName);
    }
}
