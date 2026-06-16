package Selenium.WebAutomation;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.switchTo().newWindow(WindowType.TAB);
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> it=windows.iterator();
		String parentWindow=it.next();
		String childWindow=it.next();
		driver.switchTo().window(childWindow);
		driver.get("https://rahulshettyacademy.com/course-library");
		String courseName=driver.findElement(By.xpath("//body/div[@id='root']/div[@class='min-h-screen bg-background']/section[@class='container mx-auto max-w-6xl px-6 py-10']/div[@class='grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6']/div[1]")).getText();
		//System.out.println(driver.findElement(By.xpath("//body/div[@id='root']/div[@class='min-h-screen bg-background']/section[@class='container mx-auto max-w-6xl px-6 py-10']/div[@class='grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-6']/div[1]")).getText());
		driver.switchTo().window(parentWindow);
		driver.findElement(By.cssSelector("[name='name']")).sendKeys(courseName);
		
		
		
		
		
		

	}

}
