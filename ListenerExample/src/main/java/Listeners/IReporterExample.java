package Listeners;

import org.testng.Assert;
import org.testng.annotations.Test;

public class IReporterExample 
{

	@Test
	public void f1()
	{
		Assert.assertTrue(false);
	}
	@Test
	public void f2()
	{
		Assert.assertTrue(true);
	}
	@Test
	public void f3()
	{
		Assert.assertTrue(false);
	}
	@Test(dependsOnMethods="f2")
	public void f4()
	{
		Assert.assertTrue(false);
	}
	@Test
	public void f5()
	{
		Assert.assertTrue(true);
	}
}
