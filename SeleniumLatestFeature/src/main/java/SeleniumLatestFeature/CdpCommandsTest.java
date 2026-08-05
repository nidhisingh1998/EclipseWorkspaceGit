package SeleniumLatestFeature;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v148.emulation.Emulation;

public class CdpCommandsTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		//here we basically execute CDP command directly because selenium doesn't provide method for some CDB methods, for that 
		//we need to call the method directly. or using CDP command directly
		Map deviceMatrics=new HashMap();
		deviceMatrics.put("width", 600);
		deviceMatrics.put("height", 1000);
		deviceMatrics.put("deviceScaleFactor", 50);
		deviceMatrics.put("mobile", true);
		
		driver.executeCdpCommand("Emulation.setDeviceMetricsOverride", deviceMatrics);
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");;
		driver.findElement(By.cssSelector(".navbar-toggler-icon")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Library")).click();
		driver.close();
		
		
		
		

	}

}
