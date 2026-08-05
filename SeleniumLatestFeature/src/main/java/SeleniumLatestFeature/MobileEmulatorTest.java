package SeleniumLatestFeature;

import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v148.emulation.Emulation;

public class MobileEmulatorTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		DevTools devtools=driver.getDevTools();
		//create session between Selenium code and CDP
		devtools.createSession();
		//send command to CDP Methods -> CDP methods will invoke and get access to chrome dev tools
		//It basically use to run our code into web-browser in mobile view
		//this is Selenium methods Emulation.setDeviceMetricsOverride() which return CDP method.
		devtools.send(Emulation.setDeviceMetricsOverride(450, 657, 50, true, Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");;
		driver.findElement(By.cssSelector(".navbar-toggler-icon")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Library")).click();
		driver.close();

	}

}
