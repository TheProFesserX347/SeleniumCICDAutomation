package listeners;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

	private int reRunCount = 0;
	private static final int maxReRunTry = 2;

	@Override
	public boolean retry(ITestResult result) {

		if (reRunCount < maxReRunTry) {
			reRunCount++;
			System.out.println("Retrying test: " + result.getName() + " again. Count: " + reRunCount);
			return true;
		}
		return false;
	}

	public int getRetryCount() {
		return reRunCount;
	}
}