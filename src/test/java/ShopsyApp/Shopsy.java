package ShopsyApp;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shopsy {

	
	public static void main(String[] args) {
		String expresult="What Is Shopify and How Does It Work? (2025) - Shopify India";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://www.shopify.com/in");
		driver.findElement(By.xpath("//span[text()='Resources']")).click();
		driver.findElement(By.xpath("//span[text()='What is Shopify?']")).click();
	
		
		String title = driver.getTitle();
		if(title.equals(expresult))
		{
			System.out.println("Page title verified");
		}
		else {
			System.out.println("Page is not matching");
		}
		System.out.println(title);
		
		
				}
	
	
}
