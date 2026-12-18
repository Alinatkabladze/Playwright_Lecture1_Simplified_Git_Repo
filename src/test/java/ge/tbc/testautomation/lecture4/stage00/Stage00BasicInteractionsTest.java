package ge.tbc.testautomation.lecture4.stage00;

import com.microsoft.playwright.Locator;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage00BasicInteractionsTest extends BaseTest {
    private void openDemo(String path) {
        page.navigate("https://demoqa.com/" + path);
    }

    @Test
    public void shouldEnterStudentDetailsAndChooseAHobby() {
        openDemo("automation-practice-form");
        Locator firstName = page.getByPlaceholder("First Name");
        Locator lastName = page.getByPlaceholder("Last Name");
        Locator email = page.getByPlaceholder("name@example.com");

        firstName.fill("Alex");
        // Use press() to test keyboard navigation, not just the resulting text.
        firstName.press("Tab");
        assertThat(lastName).isFocused();
        lastName.fill("Taylor");
        email.fill("alex.taylor@example.com");
        assertThat(email).hasValue("alex.taylor@example.com");

        // Click the visible labels, then verify the underlying radio and checkbox.
        page.getByText("Female").click();
        page.getByText("Reading").click();
        assertThat(page.getByLabel("Female")).isChecked();
        assertThat(page.getByLabel("Reading")).isChecked();
    }

    @Test
    public void shouldChooseColorFromNativeSelect() {
        openDemo("select-menu");
        // Only native <select> controls support selectOption().
        Locator colors = page.locator("#oldSelectMenu");
        colors.selectOption("2");
        assertThat(colors.locator("option:checked")).hasText("Green");
    }

    @Test
    public void shouldRevealSubmenuOnHover() {
        openDemo("menu");
        Locator submenu = page.getByText("SUB SUB LIST");
        assertThat(submenu).isHidden();
        page.getByText("Main Item 2").hover();
        assertThat(submenu).isVisible();
    }

    @Test
    public void shouldDropItemInTarget() {
        openDemo("droppable");
        Locator target = page.locator("#simpleDropContainer #droppable.ui-droppable");
        assertThat(target).hasText("Drop Here");
        page.locator("#draggable").dragTo(target);
        assertThat(target).hasText("Dropped!");
    }
}


