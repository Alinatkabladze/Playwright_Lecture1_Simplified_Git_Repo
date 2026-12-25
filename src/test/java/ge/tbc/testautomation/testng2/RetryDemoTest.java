package ge.tbc.testautomation.testng2;

import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryDemoTest {
    private int attempt;

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void checkProductAvailability() {
        int readyOn = Integer.getInteger("demo.readyOn", 3);
        attempt++;
        System.out.println("Attempt: " + attempt);
        Assert.assertTrue(attempt >= readyOn, "Catalog unavailable");
    }
}
