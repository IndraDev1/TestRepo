package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PDFUtils {

	public static String getDownloadDirectory() {
		return Paths.get(System.getProperty("user.home"), "Downloads").toString();
	}

    public static List<File> getLastTwoFiles() {
        Path dir = Paths.get(getDownloadDirectory());

        try {
            return Files.list(dir)
                    .filter(Files::isRegularFile)
                    .map(Path::toFile)
                    .sorted(Comparator.comparingLong(File::lastModified).reversed())
                    .limit(2)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
	
    public static String extractValue(String pdfText, String label) {
        int startIndex = pdfText.indexOf(label);
        if (startIndex == -1) {
            return null;
        }
        startIndex += label.length();
        int endIndex = pdfText.indexOf("\n", startIndex);
        if (endIndex == -1) {
            endIndex = pdfText.length();
        }
        return pdfText.substring(startIndex, endIndex).trim();
    }

}
