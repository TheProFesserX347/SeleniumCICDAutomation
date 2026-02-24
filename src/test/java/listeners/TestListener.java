package listeners;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.*;

import extentReports.ExtentReportSetup;
import utility.ScreenshotUtility;

public class TestListener implements ITestListener {

	// ThreadLocal for WebDriver and ExtentTest
	private ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

	ExtentReports extentReport = ExtentReportSetup.getReportSetup();

	Map<String, Integer> moduleTotal = new HashMap<>();
	Map<String, Integer> modulePassed = new HashMap<>();
	Map<String, Long> moduleSlowestTest = new HashMap<>();

	boolean isSystemInfoSet = false;
	String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy HH:mm:ss"));

	@Override
	public void onStart(ITestContext context) {

		System.out.println("===== Test Execution Started =====");
	}

	@Override
	public void onFinish(ITestContext context) {

		for (String module : moduleTotal.keySet()) {
			int total = moduleTotal.get(module);
			int passed = modulePassed.getOrDefault(module, 0);
			int failed = total - passed;
			double passPercent = ((double) passed / total) * 100;

			extentReport.createTest("Module Summary: " + module).info("Total Tests: " + total).info("Passed: " + passed)
					.info("Failed: " + failed).info("Pass %: " + String.format("%.2f", passPercent) + "%");
		}
		extentReport.flush();
		System.out.println("===== Test Execution Finished =====");
	}

	@Override
	public void onTestStart(ITestResult result) {

		System.out.println("\nNew Test Started: " + result.getName());

		// Create ExtentTest per thread
		ExtentTest test = extentReport.createTest(result.getMethod().getMethodName()).assignAuthor("Yamalendu")
				.assignCategory(result.getTestClass().getName());
		extentTest.set(test);

		for (String group : result.getMethod().getGroups()) {
			extentTest.get().assignCategory(group);
		}
		extentTest.get().log(Status.INFO, "Test started at: " + timeStamp);

		try {
			WebDriver currentDriver = (WebDriver) result.getTestClass().getRealClass().getField("driver")
					.get(result.getInstance());
			driver.set(currentDriver);

			if (!isSystemInfoSet) {
				Capabilities caps = ((RemoteWebDriver) currentDriver).getCapabilities();
				String browserName = System.getProperty("browser", caps.getBrowserName());
				String browserVersion = caps.getBrowserVersion();
				String headlessValue = System.getProperty("headless", "false");
				boolean headless = Boolean.parseBoolean(headlessValue);

				extentReport.setSystemInfo("Browser", browserName + " " + browserVersion);
				extentReport.setSystemInfo("Headless Mode", headless ? "HEADLESS" : "HEAD");
				extentReport.setSystemInfo("Platform", caps.getPlatformName().toString());

				StringBuilder mavenCommand = new StringBuilder("mvn clean test");
				System.getProperties().forEach((key, value) -> {
					if (key.toString().startsWith("browser") || key.toString().startsWith("headless")) {
						mavenCommand.append(" -D").append(key).append("=").append(value);
					}
				});

				extentReport.setSystemInfo("Maven Command", mavenCommand.toString());
				isSystemInfoSet = true;
			}
		} catch (Exception e) {
			extentTest.get().warning("Failed to detect browser info: " + e.getMessage());
		}
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		System.out.println("\nSuccessfully Executed Method: " + result.getName());
		extentTest.get().log(Status.PASS, "Test Case Success ✅");

		long duration = result.getEndMillis() - result.getStartMillis();
		extentTest.get().log(Status.PASS, "Test Passed ✅ Duration: " + duration + " ms");
		
		updateModuleStats(result, true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println("\nFailed Execution Method: " + result.getName());
		extentTest.get().fail(result.getThrowable());

		try {
			WebDriver currentDriver = driver.get();
			int reRunCount = 0;
			if (result.getMethod().getRetryAnalyzer(result) != null) {
				RetryAnalyzer retryAnalyzer = (RetryAnalyzer) result.getMethod().getRetryAnalyzer(result);
				reRunCount = retryAnalyzer.getRetryCount();
			}
			String screenshotName = result.getMethod().getMethodName() + "_Retry" + reRunCount + "_" + timeStamp;
			String screenShotFilePath = ScreenshotUtility.getScreenshot(screenshotName, currentDriver);
			extentTest.get().fail("Failure Screenshot" + (reRunCount + 1),
					MediaEntityBuilder.createScreenCaptureFromPath(screenShotFilePath).build());

			long duration = result.getEndMillis() - result.getStartMillis();
			extentTest.get().info("Test duration: " + duration + " ms");
		} catch (Exception e) {
			extentTest.get().fail("Failed to attach screenshot: " + e.getMessage());
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
			
		System.out.println("\nExecution Skipped Method: " + result.getName());
		extentTest.get().log(Status.SKIP, "Test Case Skipped ⚠️");
	}

	private void updateModuleStats(ITestResult result, boolean passed) {

		String module = result.getTestClass().getName();
		moduleTotal.put(module, moduleTotal.getOrDefault(module, 0) + 1);

		if (passed) {
			modulePassed.put(module, modulePassed.getOrDefault(module, 0) + 1);
		}
	}
}