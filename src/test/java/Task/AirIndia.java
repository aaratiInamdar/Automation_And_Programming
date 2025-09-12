package Task;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AirIndia {

	public static void main(String[] args) {
		
	WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.airindia.com/");
		
		driver.findElement(By.xpath("//button[text()='Accept All']")).click();		
		driver.findElement(By.xpath("//a[text()='Book & Manage']")).click();
		
		driver.findElement(By.partialLinkText("Search Flights")).click();
		WebElement from = driver.findElement(By.xpath("//label[text()='From']"));
		from.click();
		driver.findElement(By.xpath("//input[@id='flights-booking-id-1-input']")).sendKeys("Mum");
		driver.findElement(By.xpath("//span[text()='BOM, Mumbai, India, IN, Chhatrapati Shivaji Maharaj International Airport']")).click();
		
		WebElement toDest = driver.findElement(By.xpath("//input[@id='flights-booking-id-2-input']"));
		toDest.click();
		toDest.sendKeys("Swi");
		
		driver.findElement(By.xpath("//span[text()='ZRH, Zurich, Switzerland, CH, Zurich Airport']")).click();
		driver.findElement(By.xpath("//label[text()='Departure']")).click();
		driver.findElement(By.xpath("//button[text()='26']")).click();		
		driver.findElement(By.xpath("//label[text()='Return']")).click();
		driver.findElement(By.xpath("//button[text()='28']")).click();		
		driver.findElement(By.xpath("//button[text()='Done']")).click();	
		driver.findElement(By.xpath("//button[text()='Search']")).click();	
	}

}
