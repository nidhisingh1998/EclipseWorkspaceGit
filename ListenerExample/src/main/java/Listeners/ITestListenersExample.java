package Listeners;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class ITestListenersExample 
{
 
	int i=0;
	@Test
	public void testMethod1()
	{
		System.out.println("This method will passed and invoked onTestSuccess method of ITESTListener");
		int i=10;
		Assert.assertEquals(i, 10);;
	}
	@Test
	public void testMethod2()
	{
		System.out.println("This method will fail and invoked onTestFailure method of ITESTListener");
		int i=10;
		Assert.assertEquals(i, 11);;
	}
	@Test
	public void testMethod3()
	{
		System.out.println("This method will Skipp and invoked onTestSkipped method of ITESTListener");
		throw new SkipException("Skipping this test Case");
	}
	@Test (successPercentage=50,invocationCount=5)
	public void testMethod4()
	{
		i++;
		System.out.println("This method will pass but within success percentage 50 and Invocation count "+i);
		if(i==1 ||i==2)
		{
			System.out.println("This will be failed");
			Assert.assertEquals(i, 100);
		}
	}
}
