package testScripts;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class MyRetry implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int maxRetryCount = 2; // Number of retries

    @Override
    public boolean retry(ITestResult result) {

        if (retryCount < maxRetryCount) {

            retryCount++;

            System.out.println("Retrying test: " 
                    + result.getName() 
                    + " | Retry count: " + retryCount);
            
            //System.out.println("Ravi");

            return true;   // Retry test

        }

        return false;  // Stop retrying
    }
}
