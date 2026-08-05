package Listeners;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class IExecutionListenerExample {
	@BeforeSuite
	public void method1()
	{
		System.out.println("TestNG method before suite");
	}
	@BeforeMethod
	public void method2()
	{
		System.out.println("TestNG method before method");
	}
	@Test
	public void method3()
	{
		System.out.println("This is method3");
	}
	@Test
	public void method4()
	{
		System.out.println("This is method4");
	}
	@AfterMethod
	public void method5()
	{
		System.out.println("TestNG method after method");
	}
	@AfterSuite
	public void afterSuite()
	{
		System.out.println("TestNG method after suite");
	}
}
