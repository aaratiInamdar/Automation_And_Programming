package Candidates_Task;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Vtiger {

	@Test
	public void deleteOrg() throws InterruptedException
	{	
		String org="Tejas_812";
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("http://49.249.28.218:8888/");
		driver.findElement(By.name("user_name")).sendKeys("admin");
		driver.findElement(By.name("user_password")).sendKeys("admin");
		driver.findElement(By.id("submitButton")).click();	
//		driver.findElement(By.linkText("Organizations")).click();
//		
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//tr[@bgcolor=\"white\" and contains(.,'"+org+"')]//a[text()='del']")).click();
//		Thread.sleep(2500);
//		driver.switchTo().alert().accept();
//		Thread.sleep(2000);
	
		driver.findElement(By.linkText("Trouble Tickets")).click();
		String ticketNo = driver.findElement(By.xpath("//td[normalize-space(text())='TT77']")).getText();
		System.out.println(ticketNo);
		System.out.println(driver.findElement(By.xpath("//td[text()='TT78 ']")).getText());
		System.out.println("-----------------task has been executed succesfully-----------");
	}
}