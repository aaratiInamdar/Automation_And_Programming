package Candidates_Task;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Google_Auto_Suggestion {

	@Test
	public void srTest() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.google.com");	
		
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.xpath("//*[local-name()='svg']/*[@src='https://ssl.gstatic.com/gb/images/bar/al-icon.png']"));
		System.out.println(ele.isDisplayed());
		Actions act=new Actions(driver);
		act.moveToElement(ele).click().perform();
	}
	
	
	@Test
	public void handleOpenShadowRoot() throws InterruptedException
	{		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.google.com");
		driver.findElement(By.id("APjFqb")).sendKeys("java");
		List<WebElement> options = driver.findElements(By.xpath("//div[@role=\"presentation\"]"));
		
		for (WebElement opt : options) {
		
			System.out.println(opt.getText());
		}		
	}
}
