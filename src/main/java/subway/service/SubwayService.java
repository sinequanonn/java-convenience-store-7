package subway.service;

import subway.domain.Station;
import subway.domain.StationRepository;
import subway.exception.ErrorMessage;

public class SubwayService {

    public void createStation(String name) {
        Station station = new Station(name);
        StationRepository.addStation(station);
    }

    public void checkDuplicatedStation(String input) {
        if (StationRepository.isContain(input)) {
            throw new IllegalArgumentException(ErrorMessage.DUPLICATED_STATION_NAME.getMessage());
        }
    }
}
