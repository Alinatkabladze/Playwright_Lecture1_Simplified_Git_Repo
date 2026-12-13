package ge.tbc.testautomation.lecture2.stage05;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.WaitForSelectorState;
import ge.tbc.testautomation.lecture2.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage05AutoWaitAndExplicitWaitsTest extends BaseTest {
    @Test
    public void shouldWaitForDynamicElements() {
        page.navigate("https://demoqa.com/dynamic-properties");

        // Web-first assertion retries automatically until the timeout
        Locator enableAfter = page.locator("#enableAfter");
        assertThat(enableAfter).isEnabled(
                new LocatorAssertions.IsEnabledOptions().setTimeout(7000));

        // Explicit wait for an element that appears after ~5 seconds
        Locator visibleAfter = page.locator("#visibleAfter");
        visibleAfter.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(7000));
        assertThat(visibleAfter).isVisible();
    }

    @Test
    public void shouldDemonstrateAutoWaitForFillAndClick() {
        page.navigate("https://demoqa.com/automation-practice-form");

        // fill() and click() wait until the element is ready - no sleeps needed
        page.locator("#firstName").fill("Nino");
        page.locator("#lastName").fill("Ninidze");
        page.locator("label[for='gender-radio-2']").click();
        page.locator("#userNumber").fill("5551234567");
        page.locator("#submit").click();

        assertThat(page.getByText("Thanks for submitting the form")).isVisible();
    }
}

