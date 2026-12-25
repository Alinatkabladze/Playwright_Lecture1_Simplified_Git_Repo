package ge.tbc.testautomation.testng2;

import com.microsoft.playwright.Browser;

public final class DeviceFactory {
    private DeviceFactory() {}

    public static Browser.NewContextOptions options(String browser, String device) {
        Browser.NewContextOptions options = new Browser.NewContextOptions();
        if (device.equals("desktop")) return options.setViewportSize(1440, 900);

        switch (device) {
            case "tablet" -> options.setViewportSize(768, 1024).setDeviceScaleFactor(2);
            case "mobile" -> options.setViewportSize(390, 844).setDeviceScaleFactor(3);
            default -> throw new IllegalArgumentException("Unsupported device: " + device);
        }
        if (browser.equals("firefox")) {
            throw new IllegalArgumentException("Firefox does not support isMobile; use desktop");
        }
        return options.setHasTouch(true).setIsMobile(true);
    }
}
