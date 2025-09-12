package Task;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLink_DataBackToExcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		List<WebElement> listOfLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + listOfLinks.size());
        
        FileInputStream fis=new FileInputStream("C:\\Users\\Aarti\\OneDrive\\Desktop\\BrokenLinkDataOutput.xlsx");
  		 Workbook wb = WorkbookFactory.create(fis);
   		 int rowIndex=0;

        for (WebElement link : listOfLinks) {
            String url = link.getAttribute("href");

            // Check link status
         String result= checkLink(url);
              
   		 Sheet sheet = wb.getSheet("Links");
   		  Row row = sheet.createRow(rowIndex++);
             row.createCell(0).setCellValue(result);
   		 
        }
        FileOutputStream fos = new FileOutputStream("C:\\Users\\Aarti\\OneDrive\\Desktop\\BrokenLinkDataOutput.xlsx");
        wb.write(fos);
        wb.close();
        driver.quit();
	}
	
	 public static String checkLink(String linkUrl) throws EncryptedDocumentException, IOException {
	      int responseCode;
	      String result;
	      HttpURLConnection  httpConn ;
		 
		 try {
	            URL url = new URL(linkUrl);
	            
	            // 1. Open a connection to the URL
	              httpConn = (HttpURLConnection) url.openConnection();
	              
	              // 2. Set timeout for connection (3 seconds)
	              httpConn.setConnectTimeout(3000);
	              
	              // 3. Establish connection
	              httpConn.connect();
	              
	              // 4. Get HTTP response code (e.g., 200, 404)
	             responseCode = httpConn.getResponseCode();

	            if (responseCode >= 400) {
	            	
	                result=linkUrl + " is a broken link. (Status: " +responseCode+" : "+ httpConn.getResponseMessage() + " )";
	             
	            } else {
	                result = linkUrl + " is valid. (Status: " +responseCode+" : "+ httpConn.getResponseMessage() + " )";
	            }

	        } 
	        catch (Exception e) {
	            result = linkUrl + " is broken. Exception: "+e.getMessage() ;
	        
        }
			return result;

	    }
	}


