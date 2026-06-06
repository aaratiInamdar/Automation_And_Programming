package Task;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DEMO_QA_App {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://demoqa.com/");
			
		WebElement formOpt = driver.findElement(By.xpath("//h5[text()='Forms']"));
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 1000).perform();
		formOpt.click();
		driver.findElement(By.xpath("//span[text()='Practice Form']")).click();
		driver.findElement(By.id("firstName")).sendKeys("prita");
		driver.findElement(By.id("lastName")).sendKeys("sharma");
		driver.findElement(By.id("userEmail")).sendKeys("prita@gmail.com");
		driver.findElement(By.xpath("//label[@for=\"gender-radio-2\"]")).click();
		driver.findElement(By.id("userNumber")).sendKeys("1234567899");
		act.scrollByAmount(0, 1000).perform();
		driver.findElement(By.id("dateOfBirthInput")).click();
		driver.findElement(By.xpath("//div[text()='31']")).click();	
		
		driver.findElement(By.xpath("//div[@class=\"subjects-auto-complete__value-container subjects-auto-complete__value-container--is-multi css-1hwfws3\"]")).click();
		Thread.sleep(3000);

		driver.findElement(By.id("subjectsInput")).sendKeys("Maths",Keys.ENTER);
		
//		WebElement hobby = driver.findElement(By.id("hobbies-checkbox-3"));
		WebElement hobby=driver.findElement(By.xpath("//label[text()='Music']"));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(hobby));
		Thread.sleep(1500);
		hobby.click();
		
		driver.findElement(By.id("currentAddress")).sendKeys("Mumbai , Thane ");
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//div[@class=\" css-2b097c-container\"])[2]")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("react-select-3-input")).sendKeys("NCR",Keys.ENTER);
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//div[text()='Select City']")).click();
		driver.findElement(By.id("react-select-4-input")).sendKeys("Delhi",Keys.ENTER);		
		
	}
}