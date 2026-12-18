package ge.tbc.testautomation.lecture4.stage02;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.lecture4.PracticeSite.BASE_URL;

public class Stage02TabsAndPopupsTest extends BaseTest {
    @Test
    public void shouldOpenTabAndReturnToOriginalPage() {
        page.navigate(BASE_URL + "/browser-windows");

        // Start waiting before the click so the new page event cannot be missed.
        Page tab = context.waitForPage(() -> page.locator("#tabButton").click());
        assertThat(tab).hasURL(BASE_URL + "/sample");
        tab.close();

        assertThat(page.locator("#tabButton")).isVisible();
    }

    @Test
    public void shouldCapturePopupFromThisPage() {
        page.navigate(BASE_URL + "/browser-windows");

        // Unlike context.waitForPage, this only captures popups opened by this page.
        Page popup = page.waitForPopup(() -> page.locator("#windowButton").click());
        assertThat(popup.locator("#sampleHeading")).hasText("This is a sample page");
        popup.close();
    }
}


