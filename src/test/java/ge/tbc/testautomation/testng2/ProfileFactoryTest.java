package ge.tbc.testautomation.testng2;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

public class ProfileFactoryTest {
    private final String device;

    @DataProvider
    public static Object[][] profiles() {
        return new Object[][] {{"tablet"}, {"mobile"}};
    }

    @Factory(dataProvider = "profiles")
    public ProfileFactoryTest(String device) { this.device = device; }

    @Test public void touch() {
        Assert.assertEquals(DeviceFactory.options("chromium", device).hasTouch, Boolean.TRUE);
    }

    @Test public void mobileMode() {
        Assert.assertEquals(DeviceFactory.options("chromium", device).isMobile, Boolean.TRUE);
    }
}


