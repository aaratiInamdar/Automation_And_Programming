package Task;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MakeMyTrip {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.makemytrip.com/flights/");
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();

		driver.findElement(By.xpath("//li[@data-cy='roundTrip']")).click();
		WebElement formField = driver.findElement(By.xpath("//label[@for='fromCity']"));
		formField.click();

		WebElement fromField1 = driver.findElement(By.xpath("//input[@placeholder='From']"));
		fromField1.sendKeys("Mumbai");

		driver.findElement(By.xpath("//p[text()='Mumbai, India']")).click();
		driver.findElement(By.xpath("//label[@for='toCity']")).click();

		driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("Bengaluru");
		driver.findElement(By.xpath("//p[text()='Bengaluru, India']")).click();
		
		WebElement date = driver.findElement(By.xpath("//p[text()='25']"));
		Actions act=new Actions(driver);
		act.doubleClick(date).perform();
		
		driver.findElement(By.xpath("//label[@for='return']")).click();
		WebElement returDate = driver.findElement(By.xpath("//p[text()='27']"));
		act.doubleClick(returDate).perform();
		
		driver.findElement(By.xpath("//a[@class='primaryBtn font24 latoBold widgetSearchBtn ']")).click();
	}
}
