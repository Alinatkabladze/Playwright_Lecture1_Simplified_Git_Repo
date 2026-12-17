package ge.tbc.testautomation.lecture2.stage05;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Response;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.WaitForSelectorState;
import ge.tbc.testautomation.lecture2.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.setDefaultAssertionTimeout;

public class Stage05AutoWaitAndExplicitWaitsTest extends BaseTest {
    @Test
    public void shouldWaitForDynamicElements() {
        setDefaultAssertionTimeout(3000);
        page.navigate("https://demoqa.com/dynamic-properties");

        // Web-first assertion retries automatically until the timeout
        Locator enableAfter = page.locator("#enableAfter");
        assertThat(enableAfter).isEnabled(
               new LocatorAssertions.IsEnabledOptions().setTimeout(7000)
        );


  /*      // Explicit wait for an element that appears after ~5 seconds
        Locator visibleAfter = page.locator("#visibleAfter");
        visibleAfter.waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.VISIBLE)
                .setTimeout(7000));
        assertThat(visibleAfter).isVisible();*/
    }

    @Test
    public void shouldWaitForAProductCard() {
        page.navigate("https://practicesoftwaretesting.com/");

        // Wait until a product card image is visible before continuing.
        page.waitForSelector(".card-img-top");
    }

    @Test
    public void shouldWaitForCartItemCount() {
        page.navigate("https://practicesoftwaretesting.com/");
        page.getByText("Bolt Cutters").click();
        page.getByText("Add to cart").click();

        Locator cartQuantity = page.getByTestId("cart-quantity");
        // The cart indicator may not exist until the item is added.
        page.waitForCondition(() -> cartQuantity.isVisible()
                && "1".equals(cartQuantity.textContent()));
        assertThat(cartQuantity).hasText("1");
    }

    @Test
    public void shouldWaitForProductsApiAfterSorting() {
        page.navigate("https://practicesoftwaretesting.com/");
        assertThat(page.getByTestId("product-price").first()).isVisible();

        // Start listening before selecting the option that triggers the request.
        Response response = page.waitForResponse(
                result -> result.url().contains("/products?")
                        && result.url().contains("sort=")
                        && "GET".equals(result.request().method()),
                () -> page.getByTestId("sort").selectOption(
                        new SelectOption().setLabel("Price (High - Low)")));

        Assert.assertEquals(response.status(), 200);
        // An API response alone does not guarantee that the UI has finished updating.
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

