package RetryLogics;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class retry_logic implements IRetryAnalyzer {

	int start=0;
	int retry=2;
	
	@Override
	public boolean retry(ITestResult arg0) {
		if(start<retry) {
			start++;
			return true;
		}
		
		
		
		return false;
	}

}
