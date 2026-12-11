package ge.tbc.testautomation.lecture1.stage05;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.nio.file.Files;
import java.nio.file.Path;

public class Stage05ScreenshotTest {
    @Test
    public void shouldSaveScreenshot() throws Exception {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            try {
                Page page = browser.newPage();
                page.setContent("<h1>Hello Academy!</h1>");
                Path output = Path.of("target", "screenshots", "first-test.png");
                Files.createDirectories(output.getParent());
                page.screenshot(new Page.ScreenshotOptions().setPath(output));
                Assert.assertTrue(Files.exists(output));
            } finally {
                browser.close();
            }
        }
    }
}
