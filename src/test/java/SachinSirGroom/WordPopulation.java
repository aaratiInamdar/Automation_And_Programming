package SachinSirGroom;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class WordPopulation {

	@Test 
	public void test()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.worldometers.info/world-population/");
		
		WebElement population = driver.findElement(By.xpath("//h2[text()='World Population by Country']"));		
		Actions act = new Actions(driver);
		act.scrollToElement(population).perform();
		
		boolean flag = false;	
		while(flag==false) {
			 List<WebElement> countries = driver.findElements(By.xpath("//h2[contains(@id,\"country\")]/following-sibling::div[@class=\"not-prose\"]//a"));
			for (WebElement name : countries) {
				
				String countryName = name.getText();
				
				if(countryName.equals("Holy See")) {
					String worldShare = driver.findElement(By.xpath("//td[contains(.,'"+countryName+"')]/following-sibling::td[last()]")).getText();
					System.out.println(worldShare);
					flag = true;
				}
			}
			
			if(flag==false) {
				driver.findElement(By.xpath("//button[text()='›']")).click();
			}
		}	
		driver.quit();
		}
	
	
	@Test
	public void toolTipTest()
	{	
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.worldometers.info/world-population/");
		
		String option = "Food & Agriculture";
		
		driver.findElement(By.xpath("//button[contains(.,'More')]")).click();
		driver.findElement(By.xpath("//ul[contains(@class,\"text-sm\")]//a[contains(.,'"+option+"')]")).click();
		
		String countryName = "India";
		
		driver.findElement(By.xpath("//li[contains(.,'"+countryName+"')]/a")).click();
		
		WebElement graph = driver.findElement(By.xpath("//*[name()='svg' and @aria-label='Number of Undernourished in India']"));
		Actions act = new Actions(driver);
		act.scrollToElement(graph).perform();
		
		List<WebElement> years = driver.findElements(By.xpath("//*[name()='svg'and @aria-label='Number of Undernourished in India']//*[name()='g' and @class='highcharts-markers highcharts-series-0 highcharts-spline-series highcharts-tracker']//*[name()='path']"));
		
		for (WebElement year : years) {
			
			act.click(year).perform();
			List<WebElement> populationAndYear = driver.findElements(By.xpath("//*[name()='svg' and @aria-label='Number of Undernourished in India']//*[name()='tspan']/parent::* | //*[name()='svg' and @aria-label='Number of Undernourished in India']//*[name()='tspan' and @style='font-size: 0.8em;']"));
			for (WebElement population : populationAndYear) {
				System.out.println(population.getText());
			}
		}
		driver.quit();		
	}
	}

