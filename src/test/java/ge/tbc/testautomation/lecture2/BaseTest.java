package ge.tbc.testautomation.lecture2;

import com.microsoft.playwright.*;
import org.testng.annotations.*;

// Shared TestNG setup for all Lecture 2 stages (sequential tests only).
// Uses the locally installed Google Chrome (works well on macOS).
public abstract class BaseTest {
    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    @BeforeClass
    public void openBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setChannel("chrome")
                        .setHeadless(false)
                        .setSlowMo(2000)
        );
    }

    @BeforeMethod
    public void openContext() {
        context = browser.newContext();
        page = context.newPage();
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

