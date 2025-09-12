package Task;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class SubTotalOfProducts {

	WebDriver driver=new EdgeDriver();
	double sum=0;
	@Test
	public void subTotal()
	{
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.name("field-keywords")).sendKeys("iphone 15", Keys.ENTER);
		
		driver.findElement(By.xpath("//div[@class='puisg-col-inner' and contains(.,'Apple iPhone 15 (128 GB) - Blue')]//button[@name='submit.addToCart']")).click();
		String prize1 = driver.findElement(By.xpath("//div[@class='puisg-col-inner' and contains(.,'Apple iPhone 15 (128 GB) - Blue')]//span[@class='a-price-whole']")).getText();
		String prize11 = prize1.replace(",", "");
	    double prizeInt1= Double.parseDouble(prize11);
		System.out.println(prizeInt1);
				
		driver.findElement(By.xpath("//div[@class='puisg-col-inner' and contains(.,'Apple iPhone 15 (128 GB) - Pink')]//button[@name='submit.addToCart']")).click();
		String prize2 = driver.findElement(By.xpath("//div[@class='puisg-col-inner' and contains(.,'Apple iPhone 15 (128 GB) - Pink')]//span[@class='a-price-whole']")).getText();
		String prize22 = prize2.replace(",", "");
	    double prizeInt2= Double.parseDouble(prize22);
	    System.out.println(prizeInt2);

	    sum=prizeInt1 +prizeInt2;
		System.out.println(sum);
		
		driver.findElement(By.partialLinkText("Go to Cart")).click();
		String subTotal = driver.findElement(By.xpath("//span[text()='₹1,19,800.00']")).getText();
		
		String subTotal1=subTotal.substring(1).replace(",", "");
		double fix= Double.parseDouble(subTotal1);
				
		if(fix==sum)
		{
			System.out.println("amount is same ");
		}
		else {
			System.out.println("amount is not same");
		}
				driver.close();		
	}	
}
