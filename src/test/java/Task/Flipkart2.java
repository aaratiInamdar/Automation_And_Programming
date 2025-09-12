package Task;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Flipkart2 {
	
	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		Actions act=new Actions(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		driver.get("https://www.flipkart.com/");
		
		act.moveToElement(driver.findElement(By.xpath("//span[text()='Fashion']"))).perform();
	
		act.moveToElement(driver.findElement(By.linkText("Women Ethnic"))).perform();
		
		driver.findElement(By.linkText("Women Sarees")).click();
		
		String prod = driver.findElement(By.xpath("//div[@class=\"Ip5wZF\"][position()=1]")).getText();
		System.out.println(prod);
	
	}
}
