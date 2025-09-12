package Task;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class EYQuestSet {
	WebDriver driver=new ChromeDriver();
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
	Actions act=new Actions(driver);
	
	@Test
	public void fetchTileTest()
	{
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://the-internet.herokuapp.com/windows");
		String parentWinId = driver.getWindowHandle();
		driver.findElement(By.linkText("Click Here")).click();
		
		Set<String> allWindId = driver.getWindowHandles();
		allWindId.remove(parentWinId);
		
		for (String child : allWindId) {
			
				driver.switchTo().window(child);
				String title = driver.getTitle();
				System.out.println(title);
		
		}
		 driver.switchTo().window(parentWinId);
		driver.close();	
	}
	
	@Test
	public void task2() throws InterruptedException
	{
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.redbus.in/");
		WebElement fromBtn = driver.findElement(By.xpath("//div[text()='From']"));
		fromBtn.click();
		driver.findElement(By.xpath("//div[text()='Hyderabad']")).click();
		Thread.sleep(1000);
		act.sendKeys("Bangalore",Keys.ARROW_DOWN,Keys.ENTER).perform();
		driver.findElement(By.xpath("//button[text()='Search buses']")).click();
		
		List<WebElement> busesAndTimings = driver.findElements(By.xpath("//div[@class=\"travelsName___d34747\"]|//p[@class=\"boardingTime___abc589\"]|//p[@class='droppingTime___162d68']"));
		for (WebElement element : busesAndTimings) {			
		System.out.println(element.getText());
		}
	}
}
