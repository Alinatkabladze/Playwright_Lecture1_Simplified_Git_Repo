package ge.tbc.testautomation.testng2;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public abstract class BaseTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    protected Page page;

    @BeforeClass
    @Parameters({"browser", "device", "headless"})
    public void setUp(@Optional("chromium") String engine,
                      @Optional("desktop") String device,
                      @Optional("false") boolean headless) {
        System.out.println(engine + " / " + device + " / headless=" + headless);
        Browser.NewContextOptions options = DeviceFactory.options(engine, device);
        playwright = Playwright.create();
        browser = BrowserFactory.launch(playwright, engine, headless);
        context = browser.newContext(options);
        page = context.newPage();
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        try {
            if (context != null) context.close();
        } finally {
            try {
                if (browser != null) browser.close();
            } finally {
                if (playwright != null) playwright.close();
            }
        }
    }
}

