package ge.tbc.testautomation.lecture2.stage02;

import com.microsoft.playwright.Locator;
import ge.tbc.testautomation.lecture2.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage02LocatorFilteringChainingTest extends BaseTest {
    @Test
    public void shouldFilterAndChainLocators() {
        page.navigate("https://demoqa.com/automation-practice-form");

        // Chaining: search only inside the form
        Locator form = page.locator("#userForm");
        assertThat(form.locator("[placeholder='First Name']")).isVisible();

        // Nested chaining: locate the First Name field inside its section inside the form
        Locator firstName = form.locator("#userName-wrapper").locator("#firstName");
        assertThat(firstName).isVisible();

        // Filtering: keep only the label that contains "Female"
        assertThat(form.locator("label").filter(
                new Locator.FilterOptions().setHasText("Female")
        )).isVisible();
    }
}

