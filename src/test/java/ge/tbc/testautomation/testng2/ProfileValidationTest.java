package ge.tbc.testautomation.testng2;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class ProfileValidationTest {
    @DataProvider(name = "unsupportedProfiles", parallel = true)
    public Object[][] unsupportedProfiles() {
        return new Object[][] {
                {"firefox", "mobile"},
                {"firefox", "tablet"},
                {"chromium", "unknown"}
        };
    }

    @Test(dataProvider = "unsupportedProfiles", expectedExceptions = IllegalArgumentException.class,
            description = "Reject unsupported context settings before browser launch")
    public void rejectUnsupportedProfile(String browser, String device) {
        DeviceFactory.options(browser, device);
    }
}
