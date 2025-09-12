package HandlePopUp;

import java.time.Duration;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class PromptPopup 
{
	@Test
public  void prompt1() throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://demoapps.qspiders.com/");
	driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
	driver.findElement(By.xpath("//section[text()='Popups']")).click();
	driver.findElement(By.xpath("//section[text()='Javascript']")).click();
	driver.findElement(By.linkText("Prompt")).click();
	Thread.sleep(5000);
	driver.findElement(By.xpath("//td[text()='SAMSUNG Galaxy']/ancestor::tr[contains(@class,'bg-white border')]//input[@type=\"checkbox\"]")).click();
	driver.findElement(By.id("deleteButton")).click();
	Thread.sleep(1000);
	Alert alert = driver.switchTo().alert();
	alert.sendKeys("aarati");
	alert.accept();
	
}

@Test
public void prompt2() throws InterruptedException
{
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://practice-automation.com/popups/");
	driver.findElement(By.xpath("//b[text()='Prompt Popup']")).click();
	Thread.sleep(1000);
	Alert alert = driver.switchTo().alert();
	alert.sendKeys("sedrfgjhkj");

	alert.accept();
}
}
