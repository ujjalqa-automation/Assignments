package Utils;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class CsvWriterUtil {
	public static void writeToCsv(List<String[]> data, Path outputPath) throws IOException {


        try (BufferedWriter writer = Files.newBufferedWriter(outputPath)) {
            writer.write("Low,High,Last,Weight Avg\n");
            for (String[] row : data) {
                writer.write(String.join(",", row));
                writer.newLine();
            }
        }
    }

}
