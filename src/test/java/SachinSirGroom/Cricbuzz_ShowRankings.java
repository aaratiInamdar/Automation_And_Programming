package SachinSirGroom;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Cricbuzz_ShowRankings {
	@Test
	public void showRankingsAndCountry()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cricbuzz.com/");
		driver.findElement(By.linkText("Rankings")).click();
		driver.findElement(By.linkText("ODI")).click();
		 List<WebElement> player = driver.findElements(By.xpath("//div[contains(@ng-show,'batsmen-odis')]//div[contains(.,'Shubman Gill') and contains(@class,'text-center')]//div[contains(@class,'text-gray') or contains(@class,'pull')]"));
	
		 for (WebElement element : player) {
			System.out.println(element.getText());
		}
	}
	
	
	@Test
	public void showCountryOfBowlers()
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.cricbuzz.com/");
		driver.findElement(By.linkText("Rankings")).click();
		driver.findElement(By.linkText("ODI")).click();
		driver.findElement(By.linkText("Bowling")).click();
		 List<WebElement> bowler = driver.findElements(By.xpath("//div[contains(@ng-show,\"'bowlers-tests' == act_rank_format\")]/div[contains(.,'Jasprit Bumrah')]//div[contains(@class,'cb-font-12 text-gray') or contains(@class,'cb-col cb-col-17 cb-rank-tbl pull-right')]"));
		
		 for (WebElement element : bowler) {
			 System.out.println(element.getText());
		}
	}
}
