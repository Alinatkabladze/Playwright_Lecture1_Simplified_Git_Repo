package ge.tbc.testautomation.lecture4.stage01;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitUntilState;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage01IFramesTest extends BaseTest {
    @Test
    public void shouldReadHeadingsInBothDemoQaFrames() {
        page.navigate("https://demoqa.com/frames",
                new Page.NavigateOptions().setWaitUntil(WaitUntilState.DOMCONTENTLOADED));

        // Each frame has its own document, so both can use the same heading ID.
        Locator firstHeading = page.frameLocator("#frame1").locator("#sampleHeading");
        Locator secondHeading = page.frameLocator("#frame2").locator("#sampleHeading");

        assertThat(firstHeading).hasText("This is a sample page");
        assertThat(secondHeading).hasText("This is a sample page");
    }
}


