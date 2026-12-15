package ge.tbc.testautomation.lecture2.stage03;

import ge.tbc.testautomation.lecture2.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage03CssAndXPathLocatorsTest extends BaseTest {
    @Test
    public void shouldUseCssAndXPathLocators() {
        page.navigate("https://demoqa.com/automation-practice-form");

        // CSS
        assertThat(page.locator("#firstName")).isVisible();
        assertThat(page.locator(".practice-form-wrapper")).isVisible();

        // XPath
        assertThat(page.locator("xpath=//input[@id='lastName']")).isVisible();
        assertThat(page.locator("//button[@id='submit']")).isVisible();
    }
}

