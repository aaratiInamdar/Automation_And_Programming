package Task;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BrokenLinks {

	@Test
	public void handleBrokenLinkesTest()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		List<WebElement> listOfLinks = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + listOfLinks.size());
        
        for (WebElement link : listOfLinks) {
            String url = link.getAttribute("href");

            // Check link status
            checkLink(url);
        }
	}
	
	 public static void checkLink(String linkUrl) {
	        try {
	            URL url = new URL(linkUrl);
	            HttpURLConnection httpConn = (HttpURLConnection) url.openConnection();
	            httpConn.setConnectTimeout(3000);
	            httpConn.connect();
	            int responseCode = httpConn.getResponseCode();

	            if (responseCode >= 400) {
	                System.out.println(linkUrl + " is a broken link. (Status: " + responseCode + ")");
	            } else {
	                System.out.println(linkUrl + " is valid. (Status: " + responseCode + ")");
	            }

	        } catch (Exception e) {
	            System.out.println(linkUrl + " is broken. Exception: " + e.getMessage());
	        }
	    }
}
