package ge.tbc.testautomation.lecture1.stage03;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

// Optional mini demo: setArgs accepts Chromium command-line arguments.
public class Stage03ChromiumFlagsTest {
    @Test
    public void shouldLaunchWithWindowSizeFlag() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(false)
                            .setArgs(List.of("--window-size=1280,800"))
            );
            try {
                Page page = browser.newPage();
                page.setContent("<title>Chromium Flags</title>");
                Assert.assertEquals(page.title(), "Chromium Flags");
                // The browser window size is not the same as a Page viewport size.
            } finally {
                browser.close();
            }
        }
    }
}
