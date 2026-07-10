package com.mystore.helpers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * Retries a failed test once to absorb infrastructure hiccups (grid node died,
 * external site timed out). Retried results are reported by Allure as "flaky",
 * so this never hides a real, reproducible bug.
 */
public class RetryAnalyzer implements IRetryAnalyzer {

    private static final Logger logger = LoggerFactory.getLogger(RetryAnalyzer.class);
    private static final int MAX_RETRIES = 1;

    private int attempts = 0;

    @Override
    public boolean retry(ITestResult result) {
        if (attempts < MAX_RETRIES) {
            attempts++;
            logger.warn("Retrying {} (attempt {}/{})",
                    result.getMethod().getMethodName(), attempts + 1, MAX_RETRIES + 1);
            return true;
        }
        return false;
    }
}
