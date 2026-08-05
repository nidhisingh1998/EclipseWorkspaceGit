package SeleniumGrid;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class GoogleTest {
	@Test
	public void HomepageCheck() throws MalformedURLException, URISyntaxException
	{
		//ChromeOptions options = new ChromeOptions();
		DesiredCapabilities  caps=new DesiredCapabilities();
		//caps.setBrowserName("chrome");
		//caps.setPlatform(Platform.Window);
		caps.setCapability(CapabilityType.BROWSER_NAME, "chrome");
		WebDriver driver = new RemoteWebDriver(new URI("http://localhost:4444").toURL(), caps);

		driver.get("https://www.google.com");
		
		System.out.println("Title: " + driver.getTitle());
		driver.findElement(By.name("q")).sendKeys("rahul shetty");
		driver.quit();
	}

}
