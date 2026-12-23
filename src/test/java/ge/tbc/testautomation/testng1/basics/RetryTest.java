package ge.tbc.testautomation.testng1.basics;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;
import org.testng.annotations.Test;

import java.net.SocketTimeoutException;

public class RetryTest {
    private int attempts;

    @Test(retryAnalyzer = RetryTimeoutOnce.class)
    public void loadCatalog() throws SocketTimeoutException {
        System.out.println("Catalog request, attempt " + ++attempts);
        if (attempts == 1) {
            throw new SocketTimeoutException("Simulated timeout; no network call");
        }
        System.out.println("Catalog loaded");
    }

    public static class RetryTimeoutOnce implements IRetryAnalyzer {
        private boolean retried;

        @Override
        public boolean retry(ITestResult result) {
            if (retried || !(result.getThrowable() instanceof SocketTimeoutException)) {
                return false;
            }
            retried = true;
            System.out.println("Retrying " + result.getName());
            return true;
        }
    }
}
