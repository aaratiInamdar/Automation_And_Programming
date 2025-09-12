package Task;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class PaginationTable {

	@Test
	public void paginationTest() throws InterruptedException
	{	
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://testautomationpractice.blogspot.com/");
		WebElement table1 = driver.findElement(By.id("HTML8"));
		
		Actions act=new Actions(driver);
		act.scrollToElement(table1).perform();
		
		boolean flag=false;
		
		while(flag==false)
		{
			List<WebElement> namesOfProducts = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[2]"));
			for (WebElement ele : namesOfProducts) {		
				String product=ele.getText();
				
				if(product.equalsIgnoreCase("Streaming Device"))
				{
					WebElement price = driver.findElement(By.xpath("//td[contains(.,'"+product +"')]/following-sibling::td"));
					System.out.println(price.getText());
					flag=true;
				}		
			}	
			if(flag==false)
			{		
				WebElement nextPage = driver.findElement(By.xpath("//a[@class='active']/parent::li/following-sibling::li"));
				nextPage.click();
			}
		}
	}
}

