package ge.tbc.testautomation.lecture4.stage05;

import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Response;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.lecture4.PracticeSite.BASE_URL;
import static ge.tbc.testautomation.lecture4.PracticeSite.SAMPLE_FILE;
import static org.testng.Assert.assertTrue;

public class Stage05EventsTest extends BaseTest {
    @Test
    public void shouldChooseFileFromPicker() {
        page.navigate(BASE_URL + "/upload-download");
        // Unlike setInputFiles, this exercises the click that opens the picker.
        FileChooser chooser = page.waitForFileChooser(() -> page.locator("#uploadFile").click());
        chooser.setFiles(SAMPLE_FILE);
        assertThat(page.locator("#uploadedFilePath")).containsText(SAMPLE_FILE.getFileName().toString());
    }

    @Test
    public void shouldWaitForFramesPageResponse() {
        // A successful page response does not guarantee the iframe is ready yet.
        String url = BASE_URL + "/frames";
        Response response = page.waitForResponse(url, () -> page.navigate(url));
        assertTrue(response.ok(), "Page status: " + response.status());
        assertThat(page.frameLocator("#frame1").locator("#sampleHeading")).hasText("This is a sample page");
    }
}



