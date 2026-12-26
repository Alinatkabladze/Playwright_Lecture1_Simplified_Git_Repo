package ge.tbc.testautomation.testng2;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Route;
import org.testng.Assert;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

/**
 * <pre>
 * Attempt 1
 *     HTTP 503
 *     Assertion FAILED
 *         ↓
 *     TestNG RetryAnalyzer
 *         ↓
 * Attempt 2
 *     HTTP 200
 *         ↓
 *     Search button disabled
 *     Wait ~300 ms (Playwright auto-wait)
 *         ↓
 *     Search button enabled
 *     Click Search
 *         ↓
 *     Output: Loading
 *     Wait ~300 ms (Playwright assertion retry)
 *         ↓
 *     Output: 3 products
 *     PASSED
 * </pre>
 */
public class PlaywrightRetryTest {
    private int attempt;

    // Only the simulated service remembers the previous request, never the browser.
    @Test(retryAnalyzer = RetryAnalyzer.class)
    @Parameters("headless")
    public void loadCatalog(@Optional("false") boolean headless) {
        int status = ++attempt == 1 ? 503 : 200;
        try (Playwright playwright = Playwright.create();
             Browser browser = BrowserFactory.launch(playwright, "chromium", headless);
             BrowserContext context = browser.newContext()) {
            Page page = context.newPage();
            String url = "https://catalog.test/";
            page.route(url, route -> route.fulfill(new Route.FulfillOptions()
                    .setStatus(status).setContentType("text/html")
                    .setBody(status == 503 ? "Unavailable" : """
                            <button disabled>Search</button><output>Loading</output>
                            <script>
                              const button = document.querySelector('button');
                              setTimeout(() => button.disabled = false, 300);
                              button.onclick = () => setTimeout(() => {
                                document.querySelector('output').textContent = '3 products';
                              }, 300);
                            </script>
                            """)));
            Response response = page.navigate(url);
            if (response == null) throw new AssertionError("Catalog returned no HTTP response");
            System.out.printf("Attempt %d: HTTP %d%n", attempt, response.status());
            Assert.assertEquals(response.status(), 200, "Catalog response");

            // One click waits for enabled; the assertion rechecks without clicking again.
            page.getByText("Search").click();
            assertThat(page.locator("output")).hasText("3 products");
        }
    }
}

