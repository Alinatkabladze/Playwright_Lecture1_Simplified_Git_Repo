package ge.tbc.testautomation.lecture5.stage01;

import ge.tbc.testautomation.lecture3.BaseTest;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class Stage01JavaScriptTest extends BaseTest {
    @Test
    public void shouldPassJavaValuesToTheBrowser() {
        page.setContent("<h1>Fresh fruit</h1>");
        assertEquals(page.evaluate("() => document.querySelector('h1').textContent"), "Fresh fruit");

        String expected = "fruit";
        boolean found = (Boolean) page.evaluate("word => document.body.innerText.includes(word)", expected);
        assertTrue(found);
    }
}
