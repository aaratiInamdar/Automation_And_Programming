package Task;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Do {
	
	@Test
	public void doTest()
	{		
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		
//	 Dimension size = driver.manage().window().getSize();
//	 System.out.println(size.getHeight());
//	 System.out.println(size.getWidth());
//	 
//	 Dimension d = new Dimension(600, 800);
//	 driver.manage().window().setSize(d);
//	 System.out.println(d.getHeight());
//	 System.out.println(d.getWidth());
 
//	 Point position = driver.manage().window().getPosition();
//	 System.out.println(position.getX());
//	 System.out.println(position.getY());
//	 
//	 Point p = new Point(4, 5);
//	 driver.manage().window().setPosition(p);
//	 System.out.println(p.getX());
//	 System.out.println(p.getY());
		
		 WebElement ele = driver.findElement(By.xpath("//span[text()='Appliances']"));
		System.out.println(ele.isDisplayed()); 
		 System.out.println( ele.isEnabled());
		 String cssValue = ele.getCssValue("background-color");
		System.out.println(cssValue);		
	}
}
