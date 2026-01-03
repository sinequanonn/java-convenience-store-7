package subway.domain;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

public class Line {
    private String name;
    private List<String> stations = new LinkedList<>();

    public Line(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isSame(String name) {
        return name.equals(this.name);
    }

    public void createSection(List<String> stations) {
        this.stations = stations;
    }

    public void createSection(String firstStation, String lastStation) {
        stations.add(firstStation);
        stations.add(lastStation);
    }

    public void addSection(String stationName) {
        stations.add(stationName);
    }

    public void addSection(String stationName, int order) {
        stations.add(order-1, stationName);
    }

    public boolean isValidOrder(int order) {
        return stations.size() >= order;
    }

    public boolean existStation(String stationName) {
        return stations.stream()
                .anyMatch(station -> station.equals(stationName));
    }

    public List<String> getStations() {
        return stations;
    }

    public int getSectionSize() {
        return stations.size();
    }

    public void deleteStation(String name) {
        stations.remove(name);
    }
}
