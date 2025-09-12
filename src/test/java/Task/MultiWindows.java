package Task;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultiWindows {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		
		driver.switchTo().newWindow(WindowType.WINDOW.WINDOW);		
		driver.get("https://www.flipkart.com/");
		
		driver.switchTo().newWindow(WindowType.WINDOW.WINDOW);		
		driver.get("https://www.myntra.com/");
		
		driver.switchTo().newWindow(WindowType.WINDOW.WINDOW);		
		driver.get("https://www.shopsy.in/");
		
		Set<String> allId = driver.getWindowHandles();
		
		for (String oneId : allId) {
			driver.switchTo().window(oneId);
			String currentUrl = driver.getCurrentUrl();
			if(currentUrl.contains("flipkart"))
			{
				System.out.println("its flipkart");				
				System.out.println(driver.getTitle());
			}	
		}
		
		for (String amaz : allId) {
			driver.switchTo().window(amaz);
			String currentUrl = driver.getCurrentUrl();
			if(currentUrl.contains("amazon"))
			{
				System.out.println("its amazon");
				System.out.println(driver.getTitle());
			}
		}	
		System.out.println("done");
	}
}
