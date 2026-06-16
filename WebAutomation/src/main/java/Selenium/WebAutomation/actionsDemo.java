package Selenium.WebAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class actionsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://www.amazon.in/");
		WebElement ele=driver.findElement(By.cssSelector("#nav-link-accountList-nav-line-1"));
		Actions a=new Actions(driver);
		WebElement search=driver.findElement(By.id("twotabsearchtextbox"));
		a.moveToElement(search).click().keyDown(search,Keys.SHIFT).sendKeys("Hello").doubleClick().build().perform();
		a.moveToElement(ele).contextClick().perform();
		
		
		

	}

}
