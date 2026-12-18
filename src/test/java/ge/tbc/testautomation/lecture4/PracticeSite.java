package ge.tbc.testautomation.lecture4;

import java.nio.file.Path;

public final class PracticeSite {
    public static final String BASE_URL = System.getProperty(
            "lecture4.baseUrl", "https://demoqa.com").replaceFirst("/+$", "");
    public static final Path SAMPLE_FILE = Path.of("src/test/resources/sample-upload.txt");

    private PracticeSite() {}
}

