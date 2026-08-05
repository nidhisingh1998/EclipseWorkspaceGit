package Listeners;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class ISuiteListenersExample1 
{
	@BeforeSuite
	public void bsuite()
	{
		System.out.println("Before suite method for class 1 ISuiteListenersExample1");
	}
	@Test
	public void test()
	{
		System.out.println("Test method class 1 ISuiteListenersExample1");
	}
	@AfterSuite
	public void asuite()
	{
		System.out.println("After suite method for class 1 ISuiteListenersExample1");
	}

}
