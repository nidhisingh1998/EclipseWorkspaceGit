package SeleniumLatestFeature;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class fileUpload {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String downloadpath=System.getProperty("user.dir");
		HashMap<String, Object> chromeprefs = new HashMap<String, Object>();
		chromeprefs.put("profile.default_content_setting.popups", 0);
		chromeprefs.put("downloas.default_directory", downloadpath);
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("prefs", chromeprefs);
		
		WebDriver driver=new ChromeDriver(options);
		driver.get("https://www.ilovepdf.com/pdf_to_jpg");
		driver.findElement(By.xpath("//span[contains(.,'Select PDF file')]"));
		Thread.sleep(3000);
		// Upload PDF
        String pdfPath =
            "/Users/user/Downloads/autoCV__Copy_.pdf";

        WebElement upload =
            driver.findElement(By.xpath("//input[@type='file']"));

        upload.sendKeys(pdfPath);
        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#processTaskTextBtn")));
        driver.findElement(By.cssSelector("#processTaskTextBtn")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#pickfiles")));
        driver.findElement(By.cssSelector("#pickfiles")).click();
        File f=new File(downloadpath+"/ilovepdf_pages-to-jpg.zip");
        if(f.exists()) 
        {
        	Assert.assertTrue(f.exists());
        	if(f.delete())
        	{
        		System.out.println("File Deleted");
        	}
        }
        
        
        

	}

}
