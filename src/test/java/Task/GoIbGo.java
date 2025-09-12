package Task;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class GoIbGo {
	public static void main(String[] args) {
		
		String month="August 2025";
		String monthReturn="September 2025";
	
		int date=10;
		int returnDate=15;
		ChromeOptions opt=new ChromeOptions();
		opt.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(opt);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.goibibo.com/");
		driver.findElement(By.xpath("//span[@role=\"presentation\"]")).click();
		WebElement from = driver.findElement(By.xpath("//span[.='From']"));
		from.click();
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Mumbai");
		driver.findElement(By.xpath("//p[.='Chhatrapati Shivaji International Airport']")).click();
		
		driver.findElement(By.xpath("//input[@type=\"text\"]")).sendKeys("Delhi");
		driver.findElement(By.xpath("//span[text()='New Delhi, India']")).click();

//		driver.findElement(By.xpath("//span[.='Departure']")).click();
//		driver.findElement(By.xpath("//div[.='"+ month+"']/ancestor::div[@class=\"DayPicker-Months\"]/descendant::p[.='"+date+"']")).click();
//		
//		driver.findElement(By.xpath("//span[.='Return']")).click();
//		driver.findElement(By.xpath("//div[.='"+ monthReturn+"']/ancestor::div[@class=\"DayPicker-Months\"]/descendant::p[.='"+returnDate+"']")).click();

	}
}
