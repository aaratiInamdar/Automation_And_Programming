package Task;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class HandleEnableButtons {

	WebDriver driver=new EdgeDriver();
	@Test
	public void button()
	{
		driver.switchTo().frame(0);
		driver.get("https://www.amazon.in/");
		List<WebElement> elements = driver.findElements(By.cssSelector("[type=\"button\"]"));
		System.out.println(elements.size());
		
		
	}
}
