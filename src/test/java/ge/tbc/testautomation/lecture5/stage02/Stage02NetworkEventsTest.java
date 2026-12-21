package ge.tbc.testautomation.lecture5.stage02;

import com.microsoft.playwright.Response;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.lecture5.PracticeSite.*;
import static org.testng.Assert.assertEquals;

public class Stage02NetworkEventsTest extends BaseTest {
    @Test
    public void shouldObserveTheRealFruitsResponse() {
        page.onRequest(req -> System.out.println(">> " + req.method() + " " + req.url()));
        page.onResponse(res -> System.out.println("<< " + res.status() + " " + res.url()));

        Response response = page.waitForResponse(FRUITS, () -> page.navigate(DEMO));
        assertEquals(response.request().method(), "GET");
        assertEquals(response.status(), 200);
        // Response headers can arrive before the UI renders.
        assertThat(page.getByRole(AriaRole.LISTITEM).first()).isVisible();
    }
}
