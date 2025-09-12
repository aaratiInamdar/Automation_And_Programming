package SachinSirGroom;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BCCI_Men_Rankings {

	@Test
	public void rankings()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.bcci.tv/international/men/rankings/test");
		WebElement element = driver.findElement(By.xpath("//td[contains(.,'India')]/following-sibling::td[last()]/p"));
		System.out.println(element.getText());
	}
	
	@Test
	public void rankings2()
	{		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.bcci.tv/international/men/rankings/test");
		driver.findElement(By.xpath("//button[text()='T20I']")).click();
		WebElement element = driver.findElement(By.xpath("//td[contains(.,'Australia')]/following-sibling::td[last()]/p"));
		System.out.println(element.getText());
	}
}
