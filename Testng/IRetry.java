package Testng;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class IRetry implements IRetryAnalyzer {
	int failedCount=0;
	int limit=5;
	@Override
	public boolean retry(ITestResult result) {
		if(failedCount<limit)
		{
			failedCount++;
			return true;
		}
	
		return false;
	}
}