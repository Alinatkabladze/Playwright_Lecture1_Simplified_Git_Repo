package ge.tbc.testautomation.lecture5.stage01;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Route;
import com.microsoft.playwright.options.AriaRole;
import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static ge.tbc.testautomation.lecture5.PracticeSite.DEMO;
import static ge.tbc.testautomation.lecture5.PracticeSite.FRUITS;

public class Stage01ApiMockingTest extends BaseTest {
    @Test
    public void shouldDisplayOnlyTheMockedFruitsInOrder() {
        String fruits = """
                [{"id":1,"name":"Mango"}, {"id":2,"name":"Kiwi"}]
                """;
        // Register the mock before navigation triggers the API request.
        page.route(FRUITS, route -> route.fulfill(new Route.FulfillOptions()
                .setStatus(200).setContentType("application/json").setBody(fruits)));
        page.navigate(DEMO);

        Locator items = page.getByRole(AriaRole.LISTITEM);
        assertThat(items).hasCount(2);
        assertThat(items).containsText(new String[]{"Mango", "Kiwi"});
    }
}

