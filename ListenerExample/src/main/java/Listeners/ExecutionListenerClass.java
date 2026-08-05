package Listeners;

import org.testng.IExecutionListener;

public class ExecutionListenerClass implements IExecutionListener
{

	@Override
	public void onExecutionStart()
	{
		long startTime=System.currentTimeMillis();
		System.out.println("Suite Execution will started at  "+startTime);

	}
	@Override
	public void onExecutionFinish()
	{
		long endTime=System.currentTimeMillis();
		System.out.println("Suite Execution will started at  "+endTime);
	}
}
