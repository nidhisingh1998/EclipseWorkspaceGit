package SeleniumLatestFeature;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataBaseTesting {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		String host="localhost";
		String port="3306";
		
		//connecting code with database
		Connection con=DriverManager.getConnection("jdbc:mysql://"+host+":"+port+"/automation_db", "root","Rameshsingh@21");
		Statement s=con.createStatement();
		ResultSet rc=s.executeQuery("select * from credentials where scenario = 'zerobalancecard'");
		
		while(rc.next())
		{
			WebDriver driver=new ChromeDriver();
			driver.get("https://login.salesforce.com/");
			driver.findElement(By.xpath(".//*[@id='username']")).sendKeys(rc.getString("username"));
			driver.findElement(By.xpath(".//*[@id='password']")).sendKeys(rc.getString("password"));
			System.out.println(rc.getString("scenario")+"\t"+rc.getString("username")+"\t"+rc.getString("password"));
			
		}
		

	}

}
