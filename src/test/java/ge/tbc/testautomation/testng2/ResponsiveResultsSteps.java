package ge.tbc.testautomation.testng2;

import com.microsoft.playwright.Page;
import ge.tbc.testautomation.lecture3.main.pages.ProductListPage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

class ResponsiveResultsSteps extends ProductListPage {
    ResponsiveResultsSteps(Page page) {
        super(page);
    }

    void shouldShowGrid(String device) {
        int columns = switch (device) {
            case "desktop" -> 3;
            case "tablet" -> 2;
            case "mobile" -> 1;
            default -> throw new IllegalArgumentException(device);
        };
        assertThat(productTitles).hasCount(3);
        // Computed CSS lists each resolved track in pixels, e.g. "320px 320px".
        Pattern tracks = Pattern.compile("^[0-9.]+px( [0-9.]+px){" + (columns - 1) + "}$");
        assertThat(page.locator("section")).hasCSS("grid-template-columns", tracks);
    }
}
