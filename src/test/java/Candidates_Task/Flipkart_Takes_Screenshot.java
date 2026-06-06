package Candidates_Task;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

public class Flipkart_Takes_Screenshot {

	@Test
	public void takesScreenshot() throws InterruptedException, IOException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.flipkart.com/");
		
		Actions act=new Actions(driver);
		WebElement fashionOpt = driver.findElement(By.xpath("//span[text()='Fashion']"));
		String parentWindow = driver.getWindowHandle();
		
		fashionOpt.click();
act.moveToElement(driver.findElement(By.xpath("//span[text()='Men']"))).perform();		
		driver.findElement(By.xpath("//a[text()='T-Shirts']")).click();
		driver.findElement(By.xpath("//a[text()='Men Solid Polo Neck Polyester Black T-Shirt']")).click();
		Set<String> allId = driver.getWindowHandles();
		 allId.remove(parentWindow);
		for (String childId : allId) {
				driver.switchTo().window(childId);	
		}
		Thread.sleep(1000);
		act.scrollByAmount(00,1500).perform();
		TakesScreenshot tks=(TakesScreenshot)driver;
		File temp = tks.getScreenshotAs(OutputType.FILE);
		File dest=new File("./ScreenShot/FlipKart.png");
		FileHandler.copy(temp, dest);		
	}
}
