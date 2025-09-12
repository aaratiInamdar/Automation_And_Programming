package JavaPrograms;

import java.time.Duration;
import java.util.ArrayList;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OptimizedCodeTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("");
		
		ArrayList<String> list1=new ArrayList<String>();
		ArrayList<String> list2=new ArrayList<String>();
		
		list1.add("xpath");
		list1.add("xpath");
		list1.add("xpath");
		list1.add("xpath");
		
		list2.add("data");
		list2.add("data");
		list2.add("data");
		list2.add("data");
		
		for (String locator : list1) {
			WebElement element = driver.findElement(By.xpath(locator));
			for (String value : list2) {
				element.click();
				element.sendKeys(value);
			}
			
		}
		
	}

}
