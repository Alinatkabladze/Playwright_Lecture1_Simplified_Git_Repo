package ge.tbc.testautomation.lecture1.stage07;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Stage07SimplifiedTest extends BaseTest {
    @Test
    public void shouldShowHomePageTitle() {
        page.setContent("<title>Practice Page</title>");
        Assert.assertEquals(page.title(), "Practice Page");
    }
}
