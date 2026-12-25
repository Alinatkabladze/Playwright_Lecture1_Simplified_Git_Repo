package ge.tbc.testautomation.testng2;

import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParameterDemoTest {
    @Test
    @Parameters({"browser", "device"})
    public void printEnvironment(@Optional("chromium") String browser,
                                 @Optional("desktop") String device) {
        System.out.println(browser + " / " + device);
    }
}
