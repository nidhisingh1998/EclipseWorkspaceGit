package miscellaneousTopic;

import static org.testng.Assert.assertTrue;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class UploadDownload {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String filename= "/Users/user/Downloads/download.xlsx";
		String fruitName="Apple";
		String updatedValue="598";
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/upload-download-test");
		//Download File
		driver.findElement(By.id("downloadButton")).click();
		//Edit excel --> getColumnNumber of Price -getRowNumber of Apple  --> update excel with row, col
		
		int col=getColumnNumber(filename,"price");
		int row=getRowNumber(filename, "Apple");
		Assert.assertTrue(updateCell(filename,row,col,updatedValue));
		
		//Upload File
		WebElement upload=driver.findElement(By.cssSelector("input[type='file']"));
		upload.sendKeys("/Users/user/Downloads/download.xlsx");
		//Wait for sucess message to show up and wait for disappear
		By toastLocator = By.cssSelector(".Toastify__toast-body div:nth-child(2)");
		WebDriverWait w=new WebDriverWait(driver, Duration.ofSeconds(10));
		w.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));
		String toastText=driver.findElement(toastLocator).getText();	
		System.out.println(toastText);
		Assert.assertEquals("Updated Excel Data Successfully.", toastText);
		w.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));
		
		//Verify updated excel data showing in the Web tabale:
		String priceColumn=driver.findElement(By.xpath("//div[contains(text(),'Price')]")).getAttribute("data-column-id");
		String actualPrice=driver.findElement(By.xpath("//div[contains(text(),'"+fruitName+"')]/parent::div/parent::div/div[@id='cell-"+priceColumn+"-undefined']")).getText();
		System.out.println(actualPrice);
		Assert.assertEquals(updatedValue, actualPrice);
		driver.close();
		
	}

	private static int getRowNumber(String filename, String text) throws IOException {
		// TODO Auto-generated method stub
ArrayList<String> a=new ArrayList<String>();
		
		FileInputStream fis=new FileInputStream(filename);		
		XSSFWorkbook workbook=new XSSFWorkbook(fis);		
		XSSFSheet sheet=workbook.getSheet("Sheet1");		//Identify Testcases coloum by scanning the entire 1st row
		Iterator<Row>  rows= sheet.iterator();
		int k=1;		
		int rowIndex = -1;
		while(rows.hasNext())
		{
			Row row=rows.next();	
			Iterator<Cell> cells=row.cellIterator();
			while(cells.hasNext())
			{
				Cell cell=cells.next();	
				if(cell.getCellType()==CellType.STRING  && cell.getStringCellValue().equalsIgnoreCase(text))		
				{		
					rowIndex=k;
				}			
			}
			k++;
		}
		return rowIndex;
	}

	private static boolean updateCell(String filename, int row, int col, String updateValue) throws IOException {
		// TODO Auto-generated method stub
		
		FileInputStream fis=new FileInputStream(filename);		
		XSSFWorkbook workbook=new XSSFWorkbook(fis);		
		XSSFSheet sheet=workbook.getSheet("Sheet1");
		Row rowField=sheet.getRow(row-1);
		Cell cellField=rowField.getCell(col-1);
		cellField.setCellValue(updateValue);
		FileOutputStream fos=new FileOutputStream(filename);
		workbook.write(fos);
		workbook.close();
		fis.close();
		return true;
		
		
	}

	private static int getColumnNumber(String filename, String Price) throws IOException {
		
		ArrayList<String> a=new ArrayList<String>();
		
		FileInputStream fis=new FileInputStream(filename);		
		XSSFWorkbook workbook=new XSSFWorkbook(fis);		
		XSSFSheet sheet=workbook.getSheet("Sheet1");		//Identify Testcases coloum by scanning the entire 1st row
		Iterator<Row>  rows= sheet.iterator();// sheet is collection of rows		
		Row firstrow= rows.next();		
		Iterator<Cell> ce=firstrow.cellIterator();//row is collection of cells		
		int k=1;		
		int coloumn = 0;		
		while(ce.hasNext())		
		{		
			Cell value=ce.next();
		if(value.getStringCellValue().equalsIgnoreCase(Price))		
		{		
			coloumn=k;
		}
		k++;		
		}		
	System.out.println(coloumn);
		return coloumn;	
	}
	}

