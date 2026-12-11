package ge.tbc.testautomation.lecture1.stage02;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage02SearchTest {
    @Test
    public void shouldFindPliers() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            try {
                Page page = browser.newPage();
                page.navigate("https://practicesoftwaretesting.com/");
                page.locator("[placeholder='Search']").fill("Pliers");
                page.locator("button:has-text('Search')").click();
                // Wait for at least one product before counting.
                assertThat(page.locator(".card-title").first()).isVisible();
                int products = page.locator(".card-title").count();
                Assert.assertTrue(products > 0);
            } finally {
                browser.close();
            }
        }
    }
}
