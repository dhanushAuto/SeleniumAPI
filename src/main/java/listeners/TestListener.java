package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.ITestContext;
import utils.LoggerUtils;
import utils.ScreenshotUtils;
import report.ReportManager;
import org.openqa.selenium.WebDriver;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.markuputils.CodeLanguage;

/**
 * Test listener for test events
 */
public class TestListener implements ITestListener {

    private ScreenshotUtils screenshotUtils;
    private ReportManager reportManager;
    private ExtentReports extent;
    private ExtentSparkReporter sparkReporter;
    private Map<String, ExtentTest> extentTestMap = new ConcurrentHashMap<>();

    @Override
    public void onTestStart(ITestResult result) {
        String testName = result.getTestName() != null ? result.getTestName() : result.getMethod().getMethodName();
        LoggerUtils.info("Test Started: " + testName);
        reportManager = ReportManager.getInstance();
        reportManager.startTest(testName);

        // Create Extent test for this execution
        ExtentTest test = extent.createTest(testName);
        extentTestMap.put(getExtentKey(result), test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        String testName = result.getTestName() != null ? result.getTestName() : result.getMethod().getMethodName();
        LoggerUtils.info("Test Passed: " + testName);
        reportManager.endTest("PASSED");
        ExtentTest test = extentTestMap.get(getExtentKey(result));
        if (test != null) {
            test.pass("Test passed");
            // attach response if available
            String resp = getApiResponseString(result);
            if (resp != null && !resp.isEmpty()) {
                try {
                    test.info(MarkupHelper.createCodeBlock(resp, CodeLanguage.JSON));
                    reportManager.addStepResult("Response", resp);
                } catch (Exception e) {
                    LoggerUtils.error("Error attaching response to extent report: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        String testName = result.getTestName() != null ? result.getTestName() : result.getMethod().getMethodName();
        LoggerUtils.error("Test Failed: " + testName);

        // Take screenshot on failure
        String screenshotPath = takeScreenshotOnFailure(result);

        reportManager.endTest("FAILED");
        if (result.getThrowable() != null) {
            reportManager.addError(result.getThrowable().getMessage());
        }

        ExtentTest test = extentTestMap.get(getExtentKey(result));
        if (test != null) {
            if (result.getThrowable() != null) {
                test.fail(result.getThrowable());
            } else {
                test.fail("Test failed");
            }
            if (screenshotPath != null) {
                try {
                    test.addScreenCaptureFromPath(screenshotPath);
                } catch (Exception e) {
                    LoggerUtils.error("Error attaching screenshot to extent report: " + e.getMessage());
                }
            }
            // attach response if available
            String resp = getApiResponseString(result);
            if (resp != null && !resp.isEmpty()) {
                try {
                    test.info(MarkupHelper.createCodeBlock(resp, CodeLanguage.JSON));
                    reportManager.addStepResult("Response", resp);
                } catch (Exception e) {
                    LoggerUtils.error("Error attaching response to extent report: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        String testName = result.getTestName() != null ? result.getTestName() : result.getMethod().getMethodName();
        LoggerUtils.info("Test Skipped: " + testName);
        reportManager.endTest("SKIPPED");
        ExtentTest test = extentTestMap.get(getExtentKey(result));
        if (test != null) {
            test.skip("Test skipped");
            String resp = getApiResponseString(result);
            if (resp != null && !resp.isEmpty()) {
                try {
                    test.info(MarkupHelper.createCodeBlock(resp, CodeLanguage.JSON));
                    reportManager.addStepResult("Response", resp);
                } catch (Exception e) {
                    LoggerUtils.error("Error attaching response to extent report: " + e.getMessage());
                }
            }
        }
    }

    @Override
    public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
        LoggerUtils.info("Test Failed but within success percentage: " + result.getTestName());
    }

    @Override
    public void onStart(ITestContext context) {
        LoggerUtils.info("Test Suite Started: " + context.getName());

        // Initialize ReportManager and ExtentReports
        reportManager = ReportManager.getInstance();

        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"));
        String reportsDir = "target/extent-reports";
        java.io.File dir = new java.io.File(reportsDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }
        String reportPath = reportsDir + "/extent-report-" + timestamp + ".html";

        sparkReporter = new ExtentSparkReporter(reportPath);
        extent = new ExtentReports();
        extent.attachReporter(sparkReporter);

        LoggerUtils.info("Extent report will be generated at: " + new java.io.File(reportPath).getAbsolutePath());
    }

    @Override
    public void onFinish(ITestContext context) {
        LoggerUtils.info("Test Suite Finished: " + context.getName());

        // Flush extent report
        try {
            if (extent != null) {
                extent.flush();
                LoggerUtils.info("Extent report flushed");
            }
        } catch (Exception e) {
            LoggerUtils.error("Error flushing extent report: " + e.getMessage());
        }

        if (reportManager != null) {
            reportManager.generateReport("target/test-report.txt");
        }
    }

    /**
     * Helper method to take screenshot on test failure
     */
    private String takeScreenshotOnFailure(ITestResult result) {
        try {
            Object testClass = result.getInstance();
            if (testClass == null) {
                return null;
            }

            WebDriver driver = getDriverFromTestClass(testClass);
            if (driver != null) {
                screenshotUtils = new ScreenshotUtils();
                String screenshotPath = screenshotUtils.takeScreenshot(driver, result.getTestName() != null ? result.getTestName() : result.getMethod().getMethodName());
                reportManager.addScreenshot(screenshotPath);
                return screenshotPath;
            }
        } catch (Exception e) {
            LoggerUtils.error("Error taking screenshot: " + e.getMessage(), e);
        }
        return null;
    }

    /**
     * Attempt to extract API response JSON string from the test class instance (searches for an api_pages field)
     */
    private String getApiResponseString(ITestResult result) {
        try {
            Object testClass = result.getInstance();
            if (testClass == null) return null;

            // Look for a field named apiPages or any field that has a getResponse() method
            java.lang.reflect.Field[] fields = testClass.getClass().getDeclaredFields();
            for (java.lang.reflect.Field field : fields) {
                field.setAccessible(true);
                Object fieldObj = field.get(testClass);
                if (fieldObj == null) continue;

                try {
                    java.lang.reflect.Method m = fieldObj.getClass().getMethod("getResponse");
                    if (m != null) {
                        Object respObj = m.invoke(fieldObj);
                        if (respObj != null) {
                            // respObj expected to be io.restassured.response.Response
                            try {
                                // call prettyPrint() if available
                                java.lang.reflect.Method pretty = respObj.getClass().getMethod("prettyPrint");
                                Object printed = pretty.invoke(respObj);
                                if (printed != null) return printed.toString();
                            } catch (NoSuchMethodException ns) {
                                // fallback to getBody().asString()
                                try {
                                    java.lang.reflect.Method body = respObj.getClass().getMethod("getBody");
                                    Object bodyObj = body.invoke(respObj);
                                    if (bodyObj != null) {
                                        java.lang.reflect.Method asString = bodyObj.getClass().getMethod("asString");
                                        Object s = asString.invoke(bodyObj);
                                        if (s != null) return s.toString();
                                    }
                                } catch (Exception ex) {
                                    // ignore
                                }
                            }
                        }
                    }
                } catch (NoSuchMethodException e) {
                    // not the right field, continue
                }
            }
        } catch (Exception e) {
            LoggerUtils.debug("Error extracting API response: " + e.getMessage());
        }
        return null;
    }

    /**
     * Helper method to get WebDriver from test class using reflection
     */
    private WebDriver getDriverFromTestClass(Object testClass) {
        try {
            Field driverField = testClass.getClass().getDeclaredField("driver");
            driverField.setAccessible(true);
            Object driverObj = driverField.get(testClass);

            if (driverObj instanceof WebDriver) {
                return (WebDriver) driverObj;
            }
        } catch (NoSuchFieldException e) {
            LoggerUtils.debug("Driver field not found in test class");
        } catch (IllegalAccessException e) {
            LoggerUtils.debug("Cannot access driver field: " + e.getMessage());
        } catch (Exception e) {
            LoggerUtils.debug("Error retrieving driver: " + e.getMessage());
        }

        return null;
    }

    /**
     * Create a key to store/retrieve ExtentTest instances safely per test result
     */
    private String getExtentKey(ITestResult result) {
        String name = result.getTestName();
        if (name == null || name.isEmpty()) {
            name = result.getMethod().getMethodName();
        }
        return name + "_" + result.getMethod().getMethodName() + "_" + Thread.currentThread().getId();
    }
}


