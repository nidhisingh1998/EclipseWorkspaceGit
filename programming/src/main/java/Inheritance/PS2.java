package Inheritance;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class PS2 {
	int a;
	
	public PS2(int a) {
		// TODO Auto-generated constructor stub
		this.a=a;
	}
	@Test
	public void DoThis()
	{
		System.out.println("I am from PS2 class");
	}
	@BeforeTest
	public void beforeTest()
	{
		System.out.println("Exceute Before Any Testcase Execution");
	}
	@AfterTest
	public void afterTest()
	{
		System.out.println("Exceute After Any Testcase Execution");
	}
	public int Increment()
	{
		a=a+1;
		return a;
	}
	public int decrement()
	{
		a=a-1;
		return a;
	}

}
