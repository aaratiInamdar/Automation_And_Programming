package Task;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class FossilApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver=new EdgeDriver();
		Actions act= new Actions(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
		
		driver.get("https://www.fossil.com/");
		driver.findElement(By.xpath("//button[text()='Decline offer']")).click();
		
		driver.findElement(By.id("consent-tracking-button")).click();
		WebElement watch = driver.findElement(By.id("nav-link-color-Watches"));
		act.moveToElement(watch).perform();
		
			driver.findElement(By.xpath("//a[@id='nav-link-color-Watches']/parent::li//a[contains(@href,'/mens-watches') and text()='View All']")).click();		
		
//		driver.close();
	}

}
