package pairmatching.io;

import java.nio.file.Path;
import java.util.List;

public class FileReaderService {
    private static final String BACKEND_CREW_PATH = "src/main/resources/backend-crew.md";
    private static final String FRONTEND_CREW_PATH = "src/main/resources/frontend-crew.md";

    private static FileReader fileReader = new FileReader();

    public static List<String> readBackendCrew() {
        return fileReader.readOneLine(Path.of(BACKEND_CREW_PATH));
    }

    public static List<String> readFrontedCrew() {
        return fileReader.readOneLine(Path.of(FRONTEND_CREW_PATH));
    }
}
