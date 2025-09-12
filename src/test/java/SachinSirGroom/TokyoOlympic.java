package SachinSirGroom;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TokyoOlympic {

	@Test
	public void tokyoTest()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.olympics.com/en/olympic-games/tokyo-2020");
		driver.findElement(By.id("onetrust-pc-btn-handler")).click();
		driver.findElement(By.xpath("//button[text()='Reject All']")).click();
		driver.findElement(By.linkText("Results")).click();
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 1300).perform();
		   driver.findElement(By.xpath("//p[text()='Boxing']")).click();
		   act.scrollByAmount(0, 300).perform();
		   driver.findElement(By.xpath("//span[text()='Event']")).click();
		   driver.findElement(By.xpath("//p[text()=\"Men's Light Heavy (75-81kg)\"]")).click();
		   driver.findElement(By.xpath("//span[text()='Go']")).click();
		   act.scrollByAmount(0, 1400).perform();
		   WebElement element = driver.findElement(By.xpath("//h3[text()=\"Arlen LOPEZ\"]/ancestor::div[@data-row-id=\"event-result-row-1\"]//span[@class=\"sc-3431cf63-1 dhvwRN\"]"));
	System.out.println(element.getText());
	}
		
	
	@Test
	public void takyoTest2()
	{	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.olympics.com/en/olympic-games/tokyo-2020");
		driver.findElement(By.id("onetrust-pc-btn-handler")).click();
		driver.findElement(By.xpath("//button[text()='Reject All']")).click();
		driver.findElement(By.linkText("Results")).click();
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 1300).perform();
	     driver.findElement(By.xpath("//p[text()='Boxing']")).click();
	    act.scrollByAmount(0, 300).perform();
	     driver.findElement(By.xpath("//div[@class=\"sc-d0fd8f2b-3 oxuPj\"]")).click();
	     driver.findElement(By.xpath("//p[text()='Beijing 2022']")).click();
	     driver.findElement(By.xpath("//button[@data-cy='discipline-select']")).click();
	     driver.findElement(By.xpath("//p[text()='Figure skating']")).click();
	     driver.findElement(By.xpath("//span[text()='Event']")).click();
	     driver.findElement(By.xpath("//p[text()='Team Event']")).click();
		 driver.findElement(By.xpath("//span[text()='Go']")).click();
		   act.scrollByAmount(0, 1400).perform();
		    List<WebElement> country = driver.findElements(By.xpath("//div[@class=\"sc-4ffa8ad5-9 zSgGA\"]|//span[@data-cy=\"result-info-content\"]"));
		  
		    for (WebElement element : country) {
		    	 System.out.println(element.getText());
			}		   
	}
}
