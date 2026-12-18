package ge.tbc.testautomation.lecture4.stage03;

import com.microsoft.playwright.Dialog;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.concurrent.atomic.AtomicReference;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.lecture4.PracticeSite.BASE_URL;
import static org.testng.Assert.assertEquals;

public class Stage03DialogsTest extends BaseTest {
    @BeforeMethod
    public void openAlertsPage() {
        page.navigate(BASE_URL + "/alerts");
    }

    @Test
    public void shouldAcceptAlert() {
        // A registered handler must resolve the dialog before the click can finish.
        AtomicReference<String> message = new AtomicReference<>();
        page.onceDialog(dialog -> {
            message.set(dialog.message());
            dialog.accept();
        });
        page.locator("#alertButton").click();
        assertEquals(message.get(), "You clicked a button");
    }

    @Test
    public void shouldAcceptThenCancelConfirmation() {
        page.onceDialog(Dialog::accept);
        page.locator("#confirmButton").click();
        assertThat(page.locator("#confirmResult")).hasText("You selected Ok");

        page.onceDialog(Dialog::dismiss);
        page.locator("#confirmButton").click();
        assertThat(page.locator("#confirmResult")).hasText("You selected Cancel");
    }

    @Test
    public void shouldEnterTextInPrompt() {
        page.onceDialog(dialog -> dialog.accept("Alex"));
        page.locator("#promtButton").click();
        assertThat(page.locator("#promptResult")).hasText("You entered Alex");
    }
}


