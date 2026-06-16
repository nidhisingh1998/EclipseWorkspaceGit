package Framework.TestNG;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day2 {

	@Parameters({"URL"})
	@Test(groups= {"smoke"})
	public void PersonalLoan(String urlname)
	{
		System.out.println("Good");
		System.out.println(urlname);
	}
	@BeforeTest
	public void Prerequiste()
	{
		System.out.println("This Test Execute First");
	}
}
