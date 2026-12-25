package ge.tbc.testautomation.testng2;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

// One independent method, no data rows or parallel invocations.
public class RetryAnalyzer implements IRetryAnalyzer {
    private static final int MAX_RETRIES = 2;
    private int retries;

    @Override
    public boolean retry(ITestResult result) {
        if (retries >= MAX_RETRIES) return false;

        retries++;
        System.out.printf("%s: retry %d/%d after %s%n", result.getName(), retries,
                MAX_RETRIES, result.getThrowable().getMessage());
        return true;
    }
}
