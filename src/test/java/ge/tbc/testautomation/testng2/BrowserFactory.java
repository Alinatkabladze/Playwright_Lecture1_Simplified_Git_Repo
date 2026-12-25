package ge.tbc.testautomation.testng2;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;

public final class BrowserFactory {
    private BrowserFactory() {}

    public static Browser launch(Playwright playwright, String browser) {
        BrowserType engine = switch (browser) {
            case "chromium" -> playwright.chromium();
            case "firefox" -> playwright.firefox();
            case "webkit" -> playwright.webkit();
            default -> throw new IllegalArgumentException("Unsupported browser: " + browser);
        };
        return engine.launch(new BrowserType.LaunchOptions()
                .setHeadless(!Boolean.getBoolean("demo.headed")));
    }
}
