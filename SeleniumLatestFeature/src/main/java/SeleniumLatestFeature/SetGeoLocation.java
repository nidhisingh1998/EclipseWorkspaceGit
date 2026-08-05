package SeleniumLatestFeature;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;

public class SetGeoLocation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--lang=es-ES");

		ChromeDriver driver = new ChromeDriver(options);
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		//in this section we basically run our code in different geo location (localization testing). 
		//herte we basically set Geo location for the same website
		Map<String,Object> coordinates=new HashMap<String, Object>();
		//setting coordinates to span
		coordinates.put("latitude", 40.4168);
		coordinates.put("longitude", -3.7038);
		coordinates.put("accuracy", 1);
		/*
		driver.get("https://google.com");
		driver.findElement(By.name("q")).sendKeys("netflix",Keys.ENTER);
		driver.findElement(By.cssSelector(".LC20lb")).click();
		*/
		driver.get("https://www.netflix.com");
		String text=driver.findElement(By.cssSelector(".default-ltr-iqcdef-cache-19ckm4q")).getText();
		System.out.println(text);
		System.out.println(driver.getCurrentUrl());
		

	}

}
