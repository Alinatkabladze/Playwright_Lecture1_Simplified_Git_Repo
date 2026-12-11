package ge.tbc.testautomation.lecture1.stage03;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Stage03BrowserOptionsTest {
    @Test
    public void shouldLaunchVisibleBrowser() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setSlowMo(200)
            );
            try {
                Page page = browser.newPage();
                page.setContent("<title>Academy</title><h1>Hello Playwright!</h1>");
                Assert.assertEquals(page.title(), "Academy");
            } finally {
                browser.close();
            }
        }
    }
}
