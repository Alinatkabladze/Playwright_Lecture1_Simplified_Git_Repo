package ge.tbc.testautomation.testng2;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Playwright;
import ge.tbc.testautomation.lecture3.main.steps.HomeSteps;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 * One test instance, one Chromium browser, ten independent searches.
 * <pre>
 * BeforeClass: launchBrowser()
 *             ↓
 * {@literal @DataProvider} keywords() supplies 10 rows
 *             ↓
 *       Next keyword ←─────────────────────────┐
 *             ↓                                │
 * searchReturnsMatchingProducts(keyword)       │
 *             ↓                                │
 * Create a fresh context and page              │
 *             ↓                                │
 * Open store → search → check heading,         │
 * results and matching product titles          │
 *             ↓                                │
 * Close context, even on failure               │
 *             ↓                                │
 *       More rows? ───────── yes ──────────────┘
 *             ↓ no
 * AfterClass: closeBrowser()
 * </pre>
 * Each row invokes the same method. Rows run sequentially because they share
 * a browser, but no row depends on another row's page or result.
 */
public class SearchKeywordsTest {
    private Playwright playwright;
    private Browser browser;

    @BeforeClass
    @Parameters("headless")
    public void launchBrowser(@Optional("false") boolean headless) {
        playwright = Playwright.create();
        browser = BrowserFactory.launch(playwright, "chromium", headless);
    }

    // Keep rows sequential: the Playwright browser belongs to this thread.
    @DataProvider
    public Object[][] keywords() {
        return new Object[][] {
                {"iPhone"}, {"MacBook"}, {"iPod"}, {"iMac"}, {"HTC"},
                {"Canon"}, {"Nikon"}, {"Samsung"}, {"Sony"}, {"Palm"}
        };
    }

    @Test(dataProvider = "keywords")
    public void searchReturnsMatchingProducts(String keyword) {
        try (BrowserContext context = browser.newContext()) {
            new HomeSteps(context.newPage()).open()
                    .searchFor(keyword)
                    .shouldShowSearchHeading(keyword)
                    .shouldShowResults()
                    .shouldShowOnlyProductsContaining(keyword);
        }
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        try {
            if (browser != null) browser.close();
        } finally {
            if (playwright != null) playwright.close();
        }
    }
}


