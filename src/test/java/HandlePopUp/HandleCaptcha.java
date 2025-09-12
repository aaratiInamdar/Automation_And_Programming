package HandlePopUp;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleCaptcha {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.get("https://demoapps.qspiders.com/ui/captcha?sublist=0");
		
		Actions act =new Actions(driver);
		WebElement pwd = driver.findElement(By.xpath("//label[text()='Password']"));
//		WebElement capthaCheckBox = driver.findElement(By.xpath("//div[@role=\"presentation\" and contains(@class,'borderAnimation')]"));
		act.moveToElement(pwd).perform();
//		capthaCheckBox.click();

	}

}
