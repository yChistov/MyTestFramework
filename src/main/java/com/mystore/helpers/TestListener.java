package com.mystore.helpers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import static com.mystore.helpers.Driver.isDriverStarted;
import static com.mystore.helpers.Driver.screenshot;

public class TestListener implements ITestListener {

    private static final Logger logger = LoggerFactory.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {
        logger.info("{} Started", result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        logger.info("{} Passed", result.getMethod().getMethodName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        logger.error("Failed: {} — {}", result.getMethod().getMethodName(), result.getThrowable().getMessage());
        // If the failure was "browser never started / already dead", taking a screenshot
        // would itself throw and mask the real failure
        if (isDriverStarted()) {
            screenshot();
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        logger.warn("Skipped: {} — {}", result.getMethod().getMethodName(),
                result.getThrowable() != null ? result.getThrowable().getMessage() : "no reason");
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
    }

    @Override
    public void onStart(ITestContext context) {
        logger.info("========== Start: {} ==========", context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        logger.info("========== Finish: {} ==========", context.getName());
    }
}
