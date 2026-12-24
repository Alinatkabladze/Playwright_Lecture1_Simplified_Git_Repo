package ge.tbc.testautomation.testng1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import ge.tbc.testautomation.lecture3.main.steps.HomeSteps;
import ge.tbc.testautomation.lecture3.main.steps.ProductListSteps;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

// Classroom example: replace the partner-offer key with the iPhone case key before reporting.
@ZephyrScenario("TBCWEB-T409")
public class OpenIPhoneFromSearchTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private HomeSteps home;
    private ProductListSteps results;

    @BeforeClass
    public void openStoreAsGuest() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        context = browser.newContext();
        home = new HomeSteps(context.newPage()).open();
    }

    @Test(description = "Zephyr step 1: Search for iPhone and verify matching results")
    public void searchForIPhone() {
        results = home.searchFor("iPhone")
                .shouldShowSearchHeading("iPhone")
                .shouldShowResults()
                .shouldShowOnlyProductsContaining("iPhone");
    }

    @Test(dependsOnMethods = "searchForIPhone",
            description = "Zephyr step 2: Open the matching product and verify its name")
    public void openIPhoneDetails() {
        results.openFirstProduct().shouldHaveName("iPhone");
    }

    @AfterClass(alwaysRun = true)
    public void closeGuestSession() {
        if (context != null) context.close();
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
