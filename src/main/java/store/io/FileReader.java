package store.io;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileReader {
    private static final String PROMOTION_FILE_PATH = "src/main/resources/promotions.md";

    public List<String> readPromotionFile() {
        List<String> lines;
        try {
            lines = Files.readAllLines(Path.of(PROMOTION_FILE_PATH), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        lines.removeFirst();
        return lines;
    }
}
