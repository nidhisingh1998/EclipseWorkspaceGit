package SeleniumLatestFeature;

import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v147.fetch.Fetch;

public class NetworkMocking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		//this is perform by Fetch, first enable Fetch
		//In this section pause the request done some changes in actual URL then continue the request
		devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));
		//For request pausing we need to use requestPaused event of Fetch
		devTools.addListener(Fetch.requestPaused(), request ->
		{
			if(request.getRequest().getUrl().contains("shetty"))
			{
				String mockedUrl=request.getRequest().getUrl().replace("=shetty", "=BadGuy");
				System.out.println(mockedUrl);
				//continue request after mocking
				devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.empty(),  Optional.empty(),  Optional.empty(),  Optional.empty(),  Optional.empty()));

			}
			else
			{
				devTools.send(Fetch.continueRequest(request.getRequestId(), Optional.empty(),  Optional.empty(),  Optional.empty(),  Optional.empty(),  Optional.empty()));
			}
		});
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.cssSelector("button[routerlink*='/library']")).click();
       // System.out.println(driver.findElement(By.cssSelector("p")).getText());
		driver.close();
	}

}
