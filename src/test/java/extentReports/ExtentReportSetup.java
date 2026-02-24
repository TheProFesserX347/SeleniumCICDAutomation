package extentReports;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportSetup {

	public static ExtentReports getReportSetup() {

		String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy_HHmmss"));
		String extentReportDir = System.getProperty("user.dir") + "\\Extent Report" + "\\Index Report_Run " + timestamp
				+ ".html";
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(extentReportDir);

		// Extent Report Appearance & Branding
		sparkReporter.config().setReportName("Selenium Automation Results");
		sparkReporter.config().setDocumentTitle("Automation Test Execution Report");
		sparkReporter.config().setTheme(Theme.STANDARD);
		sparkReporter.config().setEncoding("utf-8");
		sparkReporter.config().setTimelineEnabled(true);
		sparkReporter.config()
				.setCss(".brand-logo {width:150px; display:block; margin:auto;}"
						+ ".test-name {font-weight:bold; color:#4CAF50;}"
						+ ".status-pass {background-color:#C8E6C9 !important;}"
						+ ".status-fail {background-color:#FFCDD2 !important;}"
						+ ".status-skip {background-color:#FFF9C4 !important;}"
						+ ".badge-primary {background-color:#4CAF50 !important;}"
						+ ".badge-danger {background-color:#F44336 !important;}"
						+ ".badge-warning {background-color:#FFC107 !important;}");
		sparkReporter.config().setJs("console.log('Enhanced Extent Report Loaded');");

		// Extent Report environment info & build context
		ExtentReports extentReport = new ExtentReports();
		extentReport.attachReporter(sparkReporter);
		extentReport.setSystemInfo("Test Run By", "Yamalendu");
		extentReport.setSystemInfo("Selenium Version", "4.x");
		extentReport.setSystemInfo("Operating System", System.getProperty("os.name"));
		extentReport.setSystemInfo("OS Version", System.getProperty("os.version"));
		extentReport.setSystemInfo("Java Version", System.getProperty("java.version"));
		extentReport.setSystemInfo("Execution Time", timestamp);
		return extentReport;
	}
}