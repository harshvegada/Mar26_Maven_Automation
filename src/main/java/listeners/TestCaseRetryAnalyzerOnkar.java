package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class TestCaseRetryAnalyzerOnkar implements IRetryAnalyzer {

    static int maxRetryCount = 1;
    int retryCount = 0;

    public boolean retry(ITestResult result) {
        if (!result.isSuccess()) {
            if (retryCount < maxRetryCount) {
                System.out.println("Retrying test " + result.getName() + " with status " + " for the " + (retryCount + 1) + " time(s).");
                System.out.println("Onkar.......");
                retryCount++;
                return true;//Retry
            }
        }
        return false;//No retry
    }

}
