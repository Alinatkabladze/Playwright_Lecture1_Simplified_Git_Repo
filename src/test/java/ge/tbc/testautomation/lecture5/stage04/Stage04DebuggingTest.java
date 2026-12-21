package ge.tbc.testautomation.lecture5.stage04;

import com.microsoft.playwright.Route;
import com.microsoft.playwright.Tracing;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import java.nio.file.Path;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.lecture5.PracticeSite.*;

public class Stage04DebuggingTest extends BaseTest {
    @Test
    public void shouldTraceFruitRendering() {
        boolean empty = Boolean.getBoolean("lecture5.empty");
        Path trace = Path.of("target", "traces", empty ? "empty.zip" : "strawberry.zip");
        context.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true).setSnapshots(true).setSources(true));
        try {
            page.route(FRUITS, route -> route.fulfill(new Route.FulfillOptions()
                    .setContentType("application/json").setBody(empty ? "[]" : STRAWBERRY)));
            page.navigate(DEMO);
            if (Boolean.getBoolean("lecture5.pause")) {
                page.pause();
            }
            // Keep the expectation fixed to reproduce the failure with empty data.
            assertThat(page.getByText("Strawberry")).isVisible();
        } finally {
            context.tracing().stop(new Tracing.StopOptions().setPath(trace));
        }
    }
}
