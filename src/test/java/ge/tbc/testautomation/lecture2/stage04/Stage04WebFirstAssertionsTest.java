package ge.tbc.testautomation.lecture2.stage04;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.assertions.LocatorAssertions;
import ge.tbc.testautomation.lecture2.BaseTest;
import org.assertj.core.api.Assertions;
import org.testng.annotations.Test;

import java.util.List;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage04WebFirstAssertionsTest extends BaseTest {
    @Test
    public void shouldUseWebFirstAssertions() {
        page.navigate("https://demoqa.com/automation-practice-form");

        Locator heading = page.getByText("Student Registration Form");
        Locator firstName = page.locator("#firstName");

        assertThat(page).hasURL("https://demoqa.com/automation-practice-form");
        assertThat(page).hasTitle("DEMOQA");
        assertThat(heading).isVisible();
        assertThat(firstName).isEditable();
        assertThat(firstName).isEmpty();

        firstName.fill("Nika");
        assertThat(firstName).hasValue("Nika");
        assertThat(firstName).not().isEmpty();
    }

    @Test
    public void shouldAssertAttributesAndCounts() {
        page.navigate("https://demoqa.com/automation-practice-form");

        Locator firstName = page.locator("#firstName");

        // Attribute and id assertions
        assertThat(firstName).hasAttribute("placeholder", "First Name");
        assertThat(firstName).hasId("firstName");

        // Count assertions: 3 gender radios, 3 hobby checkboxes
        assertThat(page.locator("input[name='gender']")).hasCount(3);
        assertThat(page.locator("input[type='checkbox']")).hasCount(3);

        // Text assertions
        assertThat(page.locator("label[for='gender-radio-1']")).hasText("Male");
        assertThat(page.locator("#submit")).containsText("Sub");
        assertThat(page.locator("#submit")).isEnabled();
    }

    @Test
    public void shouldAssertStateChanges() {
        page.navigate("https://demoqa.com/automation-practice-form");

        Locator male = page.locator("#gender-radio-1");
        Locator female = page.locator("#gender-radio-2");
        Locator sports = page.locator("#hobbies-checkbox-1");

        // Before interaction
        assertThat(male).not().isChecked();
        assertThat(sports).not().isChecked();

        // After interaction
        page.locator("label[for='gender-radio-1']").click();
        page.locator("label[for='hobbies-checkbox-1']").click();
        assertThat(male).isChecked();
        assertThat(female).not().isChecked();
        assertThat(sports).isChecked();

        // Focus assertion
        page.locator("#lastName").click();
        assertThat(page.locator("#lastName")).isFocused();
    }

    @Test
    public void shouldAssertWithCustomTimeout() {
        page.navigate("https://demoqa.com/dynamic-properties");

        // Default timeout is 5 seconds; this button appears after ~5 seconds
        assertThat(page.locator("#visibleAfter")).isVisible(
                new LocatorAssertions.IsVisibleOptions().setTimeout(10_000));
    }

    @Test
    public void shouldAssertEmployeeSalariesWithAssertJ() {
        page.navigate("https://demoqa.com/webtables");

        Locator salaryCells = page.locator(
                ".rt-tbody .rt-tr:not(.-padRow) .rt-td:nth-child(5)");

        // Playwright retries until the default three rows are present.
        assertThat(salaryCells).hasCount(3);

        List<Integer> salaries = salaryCells.allInnerTexts().stream()
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();

        // AssertJ checks the collected values without retrying.
        Assertions.assertThat(salaries)
                .isNotEmpty()
                .allSatisfy(salary -> Assertions.assertThat(salary)
                        .isGreaterThan(0)
                        .isLessThan(100_000));
    }
}

