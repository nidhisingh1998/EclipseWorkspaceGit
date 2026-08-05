package Listeners;

import org.testng.IInvokedMethod;
import org.testng.IInvokedMethodListener;
import org.testng.ITestResult;

public class IInvokedMethodListenerClass implements IInvokedMethodListener
{
	public void beforeInvocation(IInvokedMethod method, ITestResult result)
	{
		System.out.println("This method will execute before execution of all methods   "+method.getTestMethod().getMethodName());
	}
	
	public void afterInvocation(IInvokedMethod method, ITestResult result)
	{
		System.out.println("This method will execute after execution of all method  "+method.getTestMethod().getMethodName());
	}


}
