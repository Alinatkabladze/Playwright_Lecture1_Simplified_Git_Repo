package ge.tbc.testautomation.testng2;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public abstract class BaseTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    protected Page page;
    protected String profile;

    @BeforeClass
    @Parameters({"browser", "device"})
    public void setUp(@Optional("chromium") String engine, @Optional("desktop") String device)
            throws IOException {
        profile = device;
        System.out.println(engine + " / " + device);
        Browser.NewContextOptions options = DeviceFactory.options(engine, device);
        playwright = Playwright.create();
        browser = BrowserFactory.launch(playwright, engine);
        context = browser.newContext(options);
        page = context.newPage();
        try (var store = getClass().getResourceAsStream("/testng2-store.html")) {
            Objects.requireNonNull(store, "Missing testng2-store.html");
            page.setContent(new String(store.readAllBytes(), StandardCharsets.UTF_8));
        }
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

