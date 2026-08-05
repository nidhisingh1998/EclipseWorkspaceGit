package SeleniumLatestFeature;

import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v148.network.Network;
import org.openqa.selenium.devtools.v148.network.model.Request;
import org.openqa.selenium.devtools.v148.network.model.Response;


public class NetworkLogActivity {

	public static void main(String[] args) {
		// TODO Auto-generated metd stub
		ChromeDriver driver=new ChromeDriver();
		DevTools devTools=driver.getDevTools();
		devTools.createSession();
		//before doing anything on network section we need to enable network
		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
		//in this section we basically send the request and get the response from Network tab and print only 
		//that URL whose status code is 400 and above or whose status code start with 4.
		//for that we need to use two events of network class using active Listener class.
		//1. Network.requestWillBeSent event: Fired when page is about to send HTTP request.
		devTools.addListener(Network.requestWillBeSent(), request ->
		{
			Request req=request.getRequest();
			//System.out.println(req.getUrl());	
		});

		//2. Network.responseReceived: Fired when HTTP response is available.
		devTools.addListener(Network.responseReceived(), response ->
		{
			Response res=response.getResponse();
			//System.out.println(res.getUrl());
			//System.out.println(res.getStatus());
			if(res.getStatus().toString().startsWith("2"))
			{
				System.out.println(res.getUrl()+" is failing with status code "+res.getStatus());
			}
		});
		
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");
		driver.findElement(By.cssSelector("button[routerlink*='/library']")).click();

		driver.close();

	}

}
