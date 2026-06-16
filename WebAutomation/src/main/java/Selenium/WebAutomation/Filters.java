package Selenium.WebAutomation;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Filters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		driver.findElement(By.id("search-field")).sendKeys("Rice");
		List<WebElement> elementList=driver.findElements(By.cssSelector("//tr/td[1]"));
		//1 result
		List<WebElement> filteredList=elementList.stream().filter(s->s.getText().contains("Rice"))
				.collect(Collectors.toList());
		//Assert.assertTrue(filteredList.equals(elementList));
		Assert.assertEquals(elementList.size(), filteredList.size());
		driver.quit();

	}

}
