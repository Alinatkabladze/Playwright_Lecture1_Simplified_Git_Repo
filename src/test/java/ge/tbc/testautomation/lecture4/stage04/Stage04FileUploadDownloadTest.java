package ge.tbc.testautomation.lecture4.stage04;

import com.microsoft.playwright.Download;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.lecture4.PracticeSite.BASE_URL;
import static ge.tbc.testautomation.lecture4.PracticeSite.SAMPLE_FILE;
import static org.testng.Assert.assertEquals;

public class Stage04FileUploadDownloadTest extends BaseTest {
    @Test
    public void shouldSelectSampleFileForUpload() {
        page.navigate(BASE_URL + "/upload-download");
        page.locator("#uploadFile").setInputFiles(SAMPLE_FILE);
        assertThat(page.locator("#uploadedFilePath")).containsText(SAMPLE_FILE.getFileName().toString());
    }

    @Test
    public void shouldSaveDownloadBeforeContextCloses() throws IOException {
        page.navigate(BASE_URL + "/upload-download");
        Download download = page.waitForDownload(() -> page.locator("#downloadButton").click());
        assertEquals(download.suggestedFilename(), "sampleFile.jpeg");

        // Keep a copy after teardown without using a public filename as a local path.
        Path directory = Files.createDirectories(Path.of("target/downloads"));
        Path saved = directory.resolve("sampleFile.jpeg");
        download.saveAs(saved);
        assertEquals(Files.mismatch(download.path(), saved), -1L);
    }
}


