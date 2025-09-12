package SachinSirGroom;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CricBuzzTask {

	
	@Test
	public void cricBuzzTest()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.cricbuzz.com/");
		
		driver.findElement(By.linkText("Rankings")).click();
		driver.findElement(By.xpath("//a[@id=\"teams-tab\" and text()='Teams']")).click();
		List<WebElement> teams = driver.findElements(By.xpath("(//div[contains(@ng-show,'teams-tests')]//div[contains(@class,'cb-brdr-thin-btm')])[position()>3]"));
		
		int size = teams.size();
		for(int i=0 ; i<size ; i++)
		{
			System.out.println(teams.get(i).getText());

		}
	}
}
