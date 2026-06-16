package Selenium.WebAutomation;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class EcommerseApp {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(5));
		String itemsNeededToAddInCart[]= {"Cucumber", "Brocolli", "Beetroot", "Carrot"};
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		Thread.sleep(3000);
		addItems(driver, itemsNeededToAddInCart);
		driver.findElement(By.xpath("//img[@alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoCode")));
		driver.findElement(By.cssSelector(".promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector(".promoBtn")).click();
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".promoInfo")));
		System.out.println(driver.findElement(By.cssSelector(".promoInfo")).getText());
	
		
		
    //driver.quit();
		
	}
	public static void addItems(WebDriver driver, String[] itemsNeededToAddInCart )
	{
		List<WebElement> products= driver.findElements(By.cssSelector("h4.product-name"));
		for(int i=0;i<products.size();i++)
		{
			// here we are getting this Brocolli - 1kg
			String[] product= products.get(i).getText().split("-");
			String formattedString=product[0].trim();
			//format it(trim)to get actual vegetable name
			//convert array into array list for easy search
			//Check whether name you extracted is present in arraylist or not
			List itemsNeededToAddInCartArraylist=Arrays.asList(itemsNeededToAddInCart);
			int j=0;
			if(itemsNeededToAddInCartArraylist.contains(formattedString))
			{
				j++;
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				if(j==itemsNeededToAddInCart.length)
					break;
			}
		}
	}

}
