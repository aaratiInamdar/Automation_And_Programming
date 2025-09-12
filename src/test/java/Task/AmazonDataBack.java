package Task;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AmazonDataBack {

	@Test
	public void sample() throws EncryptedDocumentException, IOException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iPhone",Keys.ENTER);
		 List<WebElement> allPhones = driver.findElements(By.xpath("//h2[contains(@class,'a-size-medium a-spacing-none')]"));
			 
		int size = allPhones.size();
		FileInputStream fis=new FileInputStream("./TestData/Amazon.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		for(int i=1 ; i<size ; i++) {
			String text = allPhones.get(i-1).getText();
			System.out.println(text);		
			Row row = wb.getSheet("Sheet1").getRow(i);
			
			Cell cell = row.createCell(1);
			cell.setCellType(CellType.STRING);
			cell.setCellValue(text);		
		}	
		FileOutputStream fos=new FileOutputStream("./TestData/Amazon.xlsx");
		wb.write(fos);
		wb.close();
	}
}
