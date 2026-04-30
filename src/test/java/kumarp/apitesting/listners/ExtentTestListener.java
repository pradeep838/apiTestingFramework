package kumarp.apitesting.listners;


import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import kumarp.apitesting.utils.LogContext;

import org.testng.*;
public class ExtentTestListener implements ITestListener {

    private static ExtentReports extent = createInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public static ExtentTest getTest() {
        return test.get();
    }

    private static ExtentReports createInstance() {
        ExtentSparkReporter reporter =
                new ExtentSparkReporter("reports/extent-report/index.html");

        reporter.config().setReportName("API Automation Report");

        ExtentReports extent = new ExtentReports();
        extent.attachReporter(reporter);

        return extent;
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
       
    }

    @Override
    public void onTestSuccess(ITestResult result) {
    	
    	String logs = LogContext.getLogs();
//        if (logs != null && !logs.isEmpty()) {
//            test.get().info(logs);
//        }
        test.get().info(
        	    "<pre style='background:#f6f8fa;padding:10px;border-radius:5px;'>"
        	    + LogContext.getLogs() +
        	    "</pre>"
        	);
        LogContext.clear();  // AFTER logging
        test.get().pass("Test Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().fail(result.getThrowable());
        LogContext.clear();
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}