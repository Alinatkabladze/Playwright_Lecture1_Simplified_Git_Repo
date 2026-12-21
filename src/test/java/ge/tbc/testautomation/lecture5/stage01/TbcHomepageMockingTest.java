package ge.tbc.testautomation.lecture5.stage01;

import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class TbcHomepageMockingTest extends BaseTest {
    // DevTools → Network → Fetch/XHR: find the response containing the visible title.
    private static final String CONTENT_URL =
            "https://apigw.tbcbank.ge/api/v1/sites/pages/GUqiOzYSjyg8jPpvBdYST?locale=en-US";
    private static final String ORIGINAL = "Advantages of Mobile Bank";
    private static final String MOCK = "Mobile Bank - Playwright classroom demo";

    @Test
    public void shouldDisplayMockedMobileBankTitle() {
        page.route(CONTENT_URL, route -> {
            if (!route.request().method().equals("GET")) {
                route.resume();
                return;
            }
            // Keep the real layout and data; change only the title in this browser.
            APIResponse original = route.fetch();
            String body = original.text().replace(ORIGINAL, MOCK);
            route.fulfill(new Route.FulfillOptions().setStatus(original.status())
                    .setContentType("application/json").setBody(body));
        });

        Response content = page.waitForResponse(response ->
                response.request().method().equals("GET") && response.url().equals(CONTENT_URL),
                () -> page.navigate("https://tbcbank.ge/en"));
        assertEquals(content.status(), 200);
        assertTrue(content.text().contains(MOCK), "Check the current homepage title in DevTools: " + ORIGINAL);
        assertThat(page.getByText(MOCK, new Page.GetByTextOptions().setExact(true))).isVisible();
        if (Boolean.getBoolean("lecture5.pause")) {
            page.pause();
        }
    }
}


