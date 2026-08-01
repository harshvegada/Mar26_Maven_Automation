package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class TestCaseRetryAnalyzer implements IRetryAnalyzer {

    static int maxRetryCount = 2;
    int retryCount = 0;

    public boolean retry(ITestResult result) {
        if (!result.isSuccess()) {
            if (retryCount < maxRetryCount) {
                retryCount++;
                return true;//Retry
            }
        }
        return false;//No retry
    }

}
