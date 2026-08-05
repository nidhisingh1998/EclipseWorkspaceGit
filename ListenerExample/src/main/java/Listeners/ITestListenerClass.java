package Listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ITestListenerClass implements ITestListener
{
 public void onStart(ITestContext context)
 {
	 System.out.println("onStart Method started");
 }
 public void onFinish(ITestContext context)
 {
	 System.out.println("onFinish Method started");
 }
 public void onTestStart(ITestResult result)
 {
	 System.out.println("onTestStart Method started  "+result.getName());
 }
 public void onTestSuccess(ITestResult result)
 {
	 System.out.println("onTestSuccess Method started  "+result.getName());
 }
 public void onTestFailure(ITestResult result)
 {
	 System.out.println("onTestFailure Method started  "+result.getName());
 }
 public void onTestSkipped(ITestResult result)
 {
	 System.out.println("onTestSkipped Method started  "+result.getName());
 }
 public void onTestFailedButWithinSuccessPercentage(ITestResult result)
 {
	 System.out.println("onTestFailButWithinSuccessPercentage Method started  "+result.getName());
 }
}
