package ShopsyApp;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScript_Practice {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));	
		driver.get("https://demowebshop.tricentis.com/");
		
		JavascriptExecutor jsp=(JavascriptExecutor)driver;

//		it will find the element and the "mobiles" in the search field
		jsp.executeScript("document.getElementById('small-searchterms').value='mobiles';");
		
		WebElement loginLink = driver.findElement(By.linkText("Log in"));
		
//		it will goto the login btn and will click on that . we have take argument zero bcz there is one element that array
		jsp.executeScript("arguments[0].click()", loginLink);
	}

}
