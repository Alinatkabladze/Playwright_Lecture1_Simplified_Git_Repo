package ge.tbc.testautomation.lecture5.stage05;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Request;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.Tracing;
import ge.tbc.testautomation.lecture3.BaseTest;
import ge.tbc.testautomation.lecture3.main.pages.HomePage;
import ge.tbc.testautomation.lecture3.main.steps.HomeSteps;
import ge.tbc.testautomation.lecture3.main.steps.ProductSteps;
import org.testng.annotations.Test;

import java.nio.file.Path;
import java.util.Set;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.testng.Assert.assertEquals;

public class Stage05ShoppingTraceTest extends BaseTest {
    private static final Set<String> TRAFFIC = Set.of("document", "xhr", "fetch");

    @Test
    public void shouldKeepProductInCartAfterReload() {
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true).setSnapshots(true).setSources(true));
        try {
            page.onRequest(request -> {
                if (isStoreTraffic(request)) {
                    System.out.println(">> " + request.method() + " " + request.url());
                }
            });
            page.onResponse(response -> {
                if (isStoreTraffic(response.request())) {
                    System.out.println("<< " + response.status() + " " + response.url());
                }
            });

            System.out.println("1. Open the store");
            HomeSteps home = new HomeSteps(page).open();
            System.out.println("2. Search for iPhone and verify the results");
            var results = home.searchFor("iPhone")
                    .shouldShowSearchHeading("iPhone")
                    .shouldShowResults()
                    .shouldShowOnlyProductsContaining("iPhone");

            System.out.println("3. Open the first matching product");
            ProductSteps product = results.openFirstProduct().shouldHaveName("iPhone");
            System.out.println("4. Add to cart and verify both the POST and confirmation");
            Response added = page.waitForResponse(response ->
                    response.request().method().equals("POST") && response.url().contains("route=checkout/cart.add"),
                    product::addToCart);
            assertEquals(added.status(), 200);
            product.shouldShowAddedToCartMessage();

            System.out.println("5. Check the cart contents");
            page.navigate(HomePage.URL + "index.php?route=checkout/cart");
            Locator row = page.locator("#content table tbody tr").filter(new Locator.FilterOptions().setHasText("iPhone"));
            Locator quantity = row.locator("input[name^='quantity']");
            assertThat(quantity).hasValue("1");
            System.out.println("6. Reload and verify the saved quantity");
            page.reload();
            assertThat(quantity).hasValue("1");
            System.out.println("Cart after reload: " + row.innerText());
            if (Boolean.getBoolean("lecture5.pause")) {
                page.pause();
            }
        } finally {
            context.tracing().stop(new Tracing.StopOptions().setPath(Path.of("target/traces/shopping.zip")));
        }
    }

    private boolean isStoreTraffic(Request request) {
        return request.url().startsWith(HomePage.URL) && TRAFFIC.contains(request.resourceType());
    }
}

