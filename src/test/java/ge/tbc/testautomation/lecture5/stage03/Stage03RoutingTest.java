package ge.tbc.testautomation.lecture5.stage03;

import com.microsoft.playwright.Request;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.lecture5.PracticeSite.*;
import static org.testng.Assert.*;

public class Stage03RoutingTest extends BaseTest {
    @Test
    public void shouldResumeTheRealRequest() {
        page.route(FRUITS, Route::resume);
        Response response = page.waitForResponse(FRUITS, () -> page.navigate(DEMO));
        assertEquals(response.status(), 200);
    }

    @Test
    public void shouldRenderOnlyStrawberry() {
        page.route(FRUITS, route -> route.fulfill(new Route.FulfillOptions()
                .setStatus(200).setContentType("application/json").setBody(STRAWBERRY)));
        page.navigate(DEMO);
        assertThat(page.getByRole(AriaRole.LISTITEM)).hasCount(1);
        assertThat(page.getByText("Strawberry")).isVisible();
    }

    @Test
    public void shouldReceiveAnHttpError() {
        page.route(FRUITS, route -> route.fulfill(new Route.FulfillOptions()
                .setStatus(500).setContentType("application/json").setBody("{\"error\":\"Unavailable\"}")));
        Response response = page.waitForResponse(FRUITS, () -> page.navigate(DEMO));
        assertEquals(response.status(), 500);
        assertFalse(response.ok());
    }

    @Test
    public void shouldFailWithoutAnHttpResponse() {
        page.route(FRUITS, Route::abort);
        Request request = page.waitForRequest(FRUITS, () -> page.navigate(DEMO));
        // response() waits for a response or a transport failure.
        assertNull(request.response());
        assertNotNull(request.failure());
    }
}
