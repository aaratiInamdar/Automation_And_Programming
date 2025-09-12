package SachinSirGroom;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Paris_Olympics {

	@Test
	public void paritTest()
	{		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.bbc.com/sport/olympics/paris-2024/medals");
		driver.findElement(By.xpath("//span[text()='Medal results']")).click();
		WebElement dropDown = driver.findElement(By.xpath("//select[@id='discipline-selector' and option[text()='Artistic Gymnastics']]"));
		Select sel=new Select(dropDown);
		sel.selectByValue("Basketball");
		List<WebElement> elements = driver.findElements(By.xpath("//img[contains(@class,\"MedalIcon emhtsls0\")]/ancestor::tr/td//div[contains(@class,\"DesktopNames\")]"));
	
		for (WebElement country : elements) {
			System.out.println(country.getText());
		}
	}
}
