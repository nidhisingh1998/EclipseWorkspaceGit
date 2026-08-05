package Listeners;

import org.testng.ISuite;
import org.testng.ISuiteListener;

public class ISuiteListenerClass implements ISuiteListener
{

	public void onStart(ISuite suite1)
	{
		System.out.println("onStart Function start of ISuiteListener");
		long startTime=System.currentTimeMillis();
		System.out.println("Suite Execution will started at  "+startTime);
	}
	public void onFinish(ISuite suite2)
	{
		System.out.println("onFinish Function start of ISuiteListener");
		long endTime=System.currentTimeMillis();
		System.out.println("Suite Execution will started at  "+endTime);
	}
}
