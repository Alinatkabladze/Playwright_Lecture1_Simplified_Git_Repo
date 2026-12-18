package ge.tbc.testautomation.lecture4.stage00;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.options.MouseButton;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Stage00KeyboardAndMouseTest extends BaseTest {
    @Test
    public void shouldCorrectNameUsingKeyboardShortcuts() {
        page.navigate("https://demoqa.com/text-box");
        Locator name = page.getByPlaceholder("Full Name");
        name.fill("Alex Tylor");

        // Command+A on macOS, Control+A on Windows and Linux.
        name.press("ControlOrMeta+a");
        name.pressSequentially("Alex Taylor");
        assertThat(name).hasValue("Alex Taylor");

        name.press("Tab");
        assertThat(page.locator("#userEmail")).isFocused();
    }

    @Test
    public void shouldTriggerDoubleClickAction() {
        page.navigate("https://demoqa.com/buttons");
        page.getByText("Double Click Me").dblclick();
        assertThat(page.locator("#doubleClickMessage")).hasText("You have done a double click");
    }

    @Test
    public void shouldTriggerRightClickAction() {
        page.navigate("https://demoqa.com/buttons");
        page.getByText("Right Click Me").click(new Locator.ClickOptions().setButton(MouseButton.RIGHT));
        assertThat(page.locator("#rightClickMessage")).hasText("You have done a right click");
    }
}
