package ge.tbc.testautomation.lecture1.stage06;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class Stage06TestNGLifecycleTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    @BeforeClass
    public void openBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch();
    }

    @BeforeMethod
    public void openFreshContext() {
        context = browser.newContext();
        page = context.newPage();
    }

    @Test
    public void firstTest() {
        page.setContent("<title>First</title>");
        Assert.assertEquals(page.title(), "First");
    }

    @Test
    public void secondTest() {
        page.setContent("<title>Second</title>");
        Assert.assertEquals(page.title(), "Second");
    }

    @AfterMethod(alwaysRun = true)
    public void closeContext() {
        if (context != null) context.close();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
