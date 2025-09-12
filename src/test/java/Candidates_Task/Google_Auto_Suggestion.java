package Candidates_Task;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Google_Auto_Suggestion {

	@Test
	public void handleOpenShadowRoot() throws InterruptedException
	{
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.google.com");
//		Thread.sleep(1500);
		driver.findElement(By.id("APjFqb")).sendKeys("java");
		List<WebElement> options = driver.findElements(By.xpath("//div[@role=\"presentation\"]"));
		
		for (WebElement opt : options) {
			System.out.println(opt.getText());
		}
		
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		WebElement shadowRoot = (WebElement) js.executeScript("return arguments[0].shadowRoot", shadowHost);
//		WebElement username = shadowRoot.findElement(By.id("input"));
//		username.sendKeys("java");
	}
}
