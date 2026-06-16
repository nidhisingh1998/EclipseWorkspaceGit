package Framework.TestNG;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Day3 {
	@org.testng.annotations.BeforeClass
	public void BeforeClass()
	{
		System.out.println("Before executing any method of this Day 3 class");
	}
	@org.testng.annotations.AfterClass
	public void AfterClass()
	{
		System.out.println("After executing every method of this Day 3 class");
	}
	
	
	@org.testng.annotations.BeforeMethod
	public void BeforeMethod()
	{
	    //Selenium
		System.out.println("I will execute Before every Test Method in Day 3 class");
	}	
	@org.testng.annotations.AfterMethod
	public void AfterMethod()
	{
	    //Selenium
		System.out.println("I will execute After every Test Method in Day 3 class");
	}
	@Parameters({"URL"})
	@Test
	public void WebLoginCarLoan(String urlname)
	{
	    //Selenium
		System.out.println("Web Login Car Loan");
		System.out.println(urlname);
	}
	
	@Test(groups= {"smoke"})
	public void MobileLoginCarLoan()
	{
		//Appium
		System.out.println("Mobile Login Car Loan");
	}
	@org.testng.annotations.BeforeSuite
	public void BeforeSuite()
	{
		System.out.println("I am number one");
	}
	
	@Test(enabled=false)
	public void MobileSignInCarLoan()
	{
		//Appium
		System.out.println("Mobile SignIn Car Loan");
	}
	@Test(dataProvider="getData")
	//@Test(timeOut=4000)
	public void MobileSignoutCarLoan(String username, String password)
	{
		//Appium
		System.out.println("Mobile Signout Car Loan");
		System.out.println(username);
		System.out.println(password);
	}
	@Test (dependsOnMethods= {"WebLoginCarLoan"})
	public void APILoginCarLoan()
	{
		//Rest API Automation
		System.out.println("API Login Car Loan");
	}
	@DataProvider
	public Object[][] getData()
	{
		//Here basically three set of data and each set has username and password
		//1st Combination -> username password - good credit history
		//2nd -> Username password - no credit history
		//3rd: fraudelent credit history
		Object data[][]=new Object[3][2];
		data[0][0]="firstSetUsername";
		data[0][1]="firstPassword";
		data[1][0]="SecondSetUsername";
		data[1][1]="SecondPassword";
		data[2][0]="ThirdSetUsername";
		data[2][1]="ThirdPassword";
		return data;
		
	}
	

}
