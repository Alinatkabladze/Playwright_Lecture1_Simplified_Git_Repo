package ge.tbc.testautomation.lecture1.stage01;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Stage01FirstTest {
    @Test
    public void shouldShowThePageTitle() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setChannel("chrome")
                            .setHeadless(false)
                            .setSlowMo(200)
            );
            try {
                Page page = browser.newPage();
                page.navigate("https://demoqa.com/?utm_source=chatgpt.com");
                String title = page.title();
                Assert.assertTrue(title.contains("Practice Software Testing"));
            } finally {
                browser.close();
            }
        }
    }
}
