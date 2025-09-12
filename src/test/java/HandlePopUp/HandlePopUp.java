package HandlePopUp;

import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandlePopUp {


	WebDriver driver=new ChromeDriver();
	
	@Test
	public void hiddenPopup()
	{
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Hidden division']")).click();
		driver.findElement(By.xpath("//button[text()='Merge_Integer_Arrays Customer']")).click();
		driver.findElement(By.id("customerName")).sendKeys("aarati");
		driver.findElement(By.id("customerEmail")).sendKeys("admin@gmail.com");
		driver.findElement(By.id("prod")).sendKeys("laptop");
		driver.findElement(By.name("message")).sendKeys("ASUS is good for quality");
		driver.findElement(By.xpath("//button[text()='Submit']")).click();
	}
	
	@Test
	public void browserWindowsPopup()
	{
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Browser Windows']")).click();
		String parentId = driver.getWindowHandle();
		driver.findElement(By.xpath("//button[text()='view more']")).click();
		Set<String> allId = driver.getWindowHandles();
		   allId.remove(parentId);

		   for (String child : allId) {
			if(child!=parentId) {
			   driver.switchTo().window(child);
				WebElement addToCart = driver.findElement(By.xpath("//button[text()='Merge_Integer_Arrays to Cart']"));
			   addToCart.click();		}		
		}
	}
	
	
	@Test
	public void authenticationPopUp()
	{
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Authentication']")).click();
//		we will copy the uri of that authencation page and will send username and pwd along with uri
		driver.get("https://admin:admin@basic-auth-git-main-shashis-projects-4fa03ca5.vercel.app/");
		System.out.println("DONE");	
	}
	
	@Test
	public void fileUploadPopup()
	{
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='File Uploads']")).click();
		driver.findElement(By.xpath("//input[@type=\"file\" and @id=\"resume\"]")).sendKeys("C:\\Users\\Aarti\\Downloads\\mytextfile.txt");	
	}

	
	@Test
	public void fileDownloadPopup()
	{
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoapps.qspiders.com/");
		driver.findElement(By.xpath("//p[text()='UI Testing Concepts']")).click();
		driver.findElement(By.xpath("//section[text()='Popups']")).click();
		driver.findElement(By.xpath("//section[text()='Download']")).click();
		driver.findElement(By.id("writeArea")).sendKeys("aarti");
		driver.findElement(By.id("downloadButton")).click();
	}
	
	
}
