package SeleniumLatestFeature;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowPopup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//how to handle window basic authentication using selenium
		driver.get("https://admin:admin@the-internet.herokuapp.com/");
		driver.findElement(By.linkText("Basic Auth")).click();
		System.out.println(driver.findElement(By.tagName("h3")).getText());
		System.out.println(driver.findElement(By.tagName("p")).getText());
		

	}

}
