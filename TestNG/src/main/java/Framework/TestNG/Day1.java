package Framework.TestNG;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day1 {
	

	@AfterTest
	public void lastExecution()
	{
		System.out.println("I Will Execute Last");
	}
	@Parameters({"URL", "APIKey/username"})
	@Test(groups= {"smoke"})
	public void Demo(String urlname, String key)
	{
		System.out.println("Hello");
		  System.out.println("URL = " + urlname);
		  System.out.println("KEY = " + key);
	}
	@org.testng.annotations.AfterSuite
	public void AfterSuite()
	{
		System.out.println("I am number last");
	}

	@Parameters({"URL", "APIKey/username"})
	@Test
	public void SecondTest(String urlname, String key)
	{
		System.out.println("Hi");
		System.out.println(urlname);
		System.out.println(key);
	}
}
