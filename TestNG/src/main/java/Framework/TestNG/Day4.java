package Framework.TestNG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day4 {
	@Parameters({"URL"})
	@Test
	public void WebLoginHomeLoan(String urllname)
	{
	    //Selenium
		System.out.println("Web Login Home Personal Loan");
		//System.out.println("Web Login Home Loan");
		System.out.println(urllname);
	}
	@Test(groups= {"smoke"})
	public void MobileLoginHomeLoan()
	{
		//Appium
		System.out.println("Mobile Login Home Loan");
	}
	@Test
	public void LoginAPIHomeLoan()
	{
		//Rest API Automation
		System.out.println("Login API Home Loan");
	}

}
