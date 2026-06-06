package Task;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DemoBlaze_App {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.demoblaze.com/");
		Actions act=new Actions(driver);
		WebElement monitorOpt = driver.findElement(By.linkText("Monitors"));
		act.scrollToElement(monitorOpt).perform();
		driver.findElement(By.linkText("Laptops")).click();
		act.scrollToElement(driver.findElement(By.id("next2"))).click().perform();
		List<WebElement> laptops = driver.findElements(By.className("hrefch"));
		for (WebElement lap : laptops) {
//			Thread.sleep(1000);
			System.out.println(lap.getText());
		}	
	}
}
