package Task;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class IncognitoMode {

	public static void main(String[] args) {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		WebDriver driver = new ChromeDriver(options);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.manage().window().maximize();
		driver.get("https://chatgpt.com/?model=auto");
		String title = driver.getTitle();
		System.out.println(title);
		WebElement element = driver.findElement(By.xpath("//p[@data-placeholder='Ask anything' and @class='placeholder']"));
		element.sendKeys("tell me about incognito", Keys.ENTER);
		driver.switchTo().newWindow(WindowType.WINDOW);
		driver.get("https://www.programiz.com/java-programming/online-compiler/");
		
		
//		driver.close();
	
	}
}
