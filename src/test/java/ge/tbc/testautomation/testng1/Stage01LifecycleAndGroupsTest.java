package ge.tbc.testautomation.testng1;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.lang.reflect.Method;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage01LifecycleAndGroupsTest {
    private Playwright playwright;
    private Browser browser;
    private BrowserContext context;
    private Page page;

    @BeforeClass(alwaysRun = true)
    public void launchBrowser() {
        System.out.println("BeforeClass: launch Chromium once");
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
    }

    @BeforeMethod(alwaysRun = true)
    public void openCart(Method method) {
        System.out.println("BeforeMethod: fresh cart for " + method.getName());
        context = browser.newContext();
        page = context.newPage();
        page.setContent("<label>Quantity <input type='number' min='1' max='5' value='1'></label>");
    }

    @Test(groups = {"smoke", "regression"})
    public void quantityStartsAtOne() {
        assertThat(page.getByLabel("Quantity")).hasValue("1");
    }

    @DataProvider(name = "quantities")
    public Object[][] quantities() {
        return new Object[][]{{"0", false}, {"5", true}, {"6", false}};
    }

    @Test(groups = "regression", dataProvider = "quantities")
    public void validateQuantity(String value, boolean valid) {
        System.out.println("Quantity: " + value + ", expected valid: " + valid);
        page.getByLabel("Quantity").fill(value);
        assertThat(page.locator(valid ? "input:valid" : "input:invalid")).isVisible();
    }

    @AfterMethod(alwaysRun = true)
    public void closeCart() {
        System.out.println("AfterMethod: close this cart");
        if (context != null) context.close();
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        System.out.println("AfterClass: close Chromium once");
        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
