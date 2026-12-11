package ge.tbc.testautomation.lecture1.stage04;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.Cookie;
import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.List;

public class Stage04BrowserContextTest {
    @Test
    public void shouldKeepTwoUsersSeparate() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch();
            try {
                BrowserContext userA = browser.newContext();
                BrowserContext userB = browser.newContext();
                try {
                    Page pageA = userA.newPage();
                    Page pageB = userB.newPage();
                    pageA.setContent("<h1>User A</h1>");
                    pageB.setContent("<h1>User B</h1>");

                    userA.addCookies(List.of(
                            new Cookie("academy_user", "A").setUrl("https://example.com")
                    ));
                    Assert.assertEquals(userA.cookies("https://example.com").size(), 1);
                    Assert.assertTrue(userB.cookies("https://example.com").isEmpty());
                } finally {
                    userA.close();
                    userB.close();
                }
            } finally {
                browser.close();
            }
        }
    }
}
