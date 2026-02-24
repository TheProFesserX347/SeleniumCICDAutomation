package listeners;

import org.testng.IDataProviderListener;
import org.testng.IDataProviderMethod;
import org.testng.ITestContext;
import org.testng.ITestNGMethod;

public class DataProviderListeners implements IDataProviderListener {

	@Override
	public void beforeDataProviderExecution(IDataProviderMethod dataProviderMethod, ITestNGMethod method,
			ITestContext context) {
		System.out.println("\nExecuting data provider: " + dataProviderMethod.getName()
				+ " for test: " + method.getMethodName());
	}

	@Override
	public void afterDataProviderExecution(IDataProviderMethod dataProviderMethod, ITestNGMethod method,
			ITestContext context) {
		System.out.println("\nData provider completed: " + dataProviderMethod.getName());
	}
}