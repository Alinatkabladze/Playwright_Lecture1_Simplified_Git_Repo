package ge.tbc.testautomation.testng2;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class WorkerListener implements ITestListener {
    @Override
    public void onTestStart(ITestResult result) {
        log("START", result);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        log("PASS", result);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        log("FAIL", result);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        log("SKIP", result);
    }

    private void log(String event, ITestResult result) {
        System.out.printf("[%s] %s | %s | %s%n", Thread.currentThread().getName(),
                result.getTestContext().getName(), event, result.getName());
    }
}
