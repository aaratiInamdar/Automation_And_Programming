package ShopsyApp;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class TranslateXpath {
	@Test
	public void amazojn() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//span[text()='Electronics']")).click();
		driver.findElement(By.xpath("//a[text()='Bluetooth Headphones']")).click();
		Actions act = new Actions(driver);
		act.scrollByAmount(0, 500).perform();
		WebElement element = driver.findElement(By.xpath("//div[translate(text(), ',','') = '1199']"));
		System.out.println(element.getText());
	}
}