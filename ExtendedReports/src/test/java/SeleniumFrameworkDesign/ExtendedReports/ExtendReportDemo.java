package SeleniumFrameworkDesign.ExtendedReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReportDemo {
	ExtentReports extent;
	@org.testng.annotations.BeforeTest
	public void config()
	{
	 String path = System.getProperty("user.dir") + "/reports/index.html";
	 ExtentSparkReporter reporter=new ExtentSparkReporter(path);
	 reporter.config().setReportName("Web Automation Result");
	 reporter.config().setDocumentTitle("Test Result");
	 
	 extent=new ExtentReports();
	 extent.attachReporter(reporter);
	 extent.setSystemInfo("Tester", "Nidhi Singh");
	 
	 
	}
	
	@Test
	public void initialDemo()
	{
		ExtentTest test=extent.createTest("Initial Demo");
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/");
		System.out.println(driver.getTitle());
		driver.close();
		test.fail("Result do not match");
		extent.flush();
		
	}

}
