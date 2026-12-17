package ge.tbc.testautomation.lecture2.stage01;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.lecture2.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage01RecommendedLocatorsTest extends BaseTest {
    @Test
    public void shouldUseRoleTextAndPlaceholderLocators() {
        page.navigate("https://demoqa.com/automation-practice-form");

        assertThat(page.getByText("Student Registration Form")).isVisible();
        assertThat(page.getByPlaceholder("First Name")).isVisible();
        assertThat(page.getByPlaceholder("Last Name")).isVisible();
        assertThat(page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName("Submit"))).isVisible();
        page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setLevel(5)
                        .setName("Student Registration Form")).isVisible();


    }

    @Test
    public void shouldUseSemanticLocatorsOnTbcBank() {
        page.navigate("https://www.tbcbank.ge/web/ka");

        assertThat(page.locator("header").first()).isVisible();
        assertThat(page.locator("main").first()).isVisible();
        assertThat(page.getByRole(AriaRole.LINK).first()).isVisible();
        page.locator("//app-cta-section")
                .filter(new Locator.FilterOptions()
                        .setHasText("გახდი თიბისის მომხმარებელი 30 წამში"))
                .getByRole(AriaRole.BUTTON,
                        new Locator.GetByRoleOptions().setName("ვრცლად"))
                .click();
    }
}

