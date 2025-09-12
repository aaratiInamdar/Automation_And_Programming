package Task;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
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
import org.openqa.selenium.support.ui.Select;

public class FlipKart {
 public WebElement list=null;
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://www.flipkart.com/");
		WebElement searchBox = driver.findElement(By.xpath("//input[@name='q']"));
		searchBox.sendKeys("IPhone" +Keys.ENTER);

		List<WebElement> phones = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
//		for (WebElement list : phones) {
//			System.out.println(list.getText());
//		}
		 
		 for (int i=0; i<24; i++) {
			 
			 String text = phones.get(i).getText();
			 
			 FileInputStream fis=new FileInputStream("C:\\Users\\Aarti\\OneDrive\\Documents\\FlipKartTask.xlsx");
				Workbook wb = WorkbookFactory.create(fis);
				 Cell cell = wb.getSheet("Sheet1").getRow(i+1).createCell(1);
				 cell.setCellType(CellType.STRING);
			cell.setCellValue(text);
			FileOutputStream fos=new FileOutputStream("C:\\Users\\Aarti\\OneDrive\\Documents\\FlipKartTask.xlsx");
			wb.write(fos);
			wb.close();
			
		 }
	
				
	}
}
