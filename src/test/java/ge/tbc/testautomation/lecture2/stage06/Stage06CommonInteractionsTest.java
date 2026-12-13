package ge.tbc.testautomation.lecture2.stage06;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.lecture2.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage06CommonInteractionsTest extends BaseTest {
    @Test
    public void shouldFillCheckAndClickDemoQaForm() {
        page.navigate("https://demoqa.com/automation-practice-form");

        page.locator("#firstName").fill("Nika");
        page.locator("#lastName").fill("Beridze");
        page.locator("#userEmail").fill("nika@example.com");
        assertThat(page.locator("#userEmail")).hasValue("nika@example.com");

        page.locator("label[for='gender-radio-1']").click();
        assertThat(page.locator("#gender-radio-1")).isChecked();

        page.locator("#userNumber").fill("5551234567");
        assertThat(page.locator("#userNumber")).hasValue("5551234567");

        page.locator("label[for='hobbies-checkbox-1']").click();
        assertThat(page.locator("#hobbies-checkbox-1")).isChecked();

        page.locator("#currentAddress").fill("Tbilisi");
        assertThat(page.locator("#currentAddress")).hasValue("Tbilisi");

        page.locator("#submit").click();

        // The confirmation dialog shows the submitted data
        Locator dialog = page.getByRole(AriaRole.DIALOG);
        assertThat(dialog).isVisible();
        assertThat(dialog).containsText("Thanks for submitting the form");
        assertThat(dialog).containsText("Nika Beridze");
        assertThat(dialog).containsText("nika@example.com");
        assertThat(dialog).containsText("5551234567");
    }

    @Test
    public void shouldSeeTbcBankHeaderLinks() {
        page.navigate("https://www.tbcbank.ge/web/ka");

        assertThat(page.locator("header").first()).isVisible();
        assertThat(page.locator("header a").first()).isVisible();
        assertThat(page.locator("main").first()).isVisible();
    }
}

