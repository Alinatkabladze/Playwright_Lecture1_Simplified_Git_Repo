package ge.tbc.testautomation.lecture4.stage00;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage00CustomDropdownsTest extends BaseTest {
    @Test
    public void shouldChooseAnOptionFromAGroupedDropdown() {
        page.navigate("https://demoqa.com/select-menu");

        // This widget renders a menu, not a native <select>, so click its option.
        Locator dropdown = page.locator("#withOptGroup");
        dropdown.click();
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Group 2, option 1")).click();
        assertThat(dropdown.getByText("Group 2, option 1", new Locator.GetByTextOptions().setExact(true)))
                .isVisible();
    }

    @Test
    public void shouldChooseMultipleColorsFromSuggestions() {
        page.navigate("https://demoqa.com/auto-complete");
        Locator input = page.locator("#autoCompleteMultipleInput");
        Locator colors = page.locator("#autoCompleteMultiple");

        input.fill("Blu");
        page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Blue")).click();

        // Wait for the filtered suggestion before confirming with the keyboard.
        input.fill("Gre");
        assertThat(page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("Green"))).isVisible();
        input.press("Enter");
        Locator.GetByTextOptions exact = new Locator.GetByTextOptions().setExact(true);
        assertThat(colors.getByText("Green", exact)).isVisible();
        assertThat(colors.getByText("Blue", exact)).isVisible();
        assertThat(input).hasValue("");
    }
}

