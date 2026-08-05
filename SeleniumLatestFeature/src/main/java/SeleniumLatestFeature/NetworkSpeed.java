package SeleniumLatestFeature;

import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.network.Network;

public class NetworkSpeed {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		//in this case we bassically try to execute our test cases with the help of desired speed of data
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		//devTools.send(Network.emulateNetworkConditions(false, 3000, 20000, 100000, Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		//devTools.send(Network.overrideNetworkState(false, 3000, 20000, 100000, Optional.empty()));
		long startTime=System.currentTimeMillis();
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.cssSelector("button[routerlink*='/library']")).click();
		long endTime=System.currentTimeMillis();
		System.out.print(endTime-startTime);
		//866-813
		driver.close();

	}

}
