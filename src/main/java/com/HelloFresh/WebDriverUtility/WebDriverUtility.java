package com.HelloFresh.WebDriverUtility;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.HelloFresh.ObjectRepository.RestaurantPageOR;


public class WebDriverUtility {
 public WebDriver driver=null;
	RestaurantPageOR rp=new RestaurantPageOR(driver);
	   public void getMaximize(WebDriver driver) {
		   driver.manage().window().maximize();
	   }
	   
	   public void waitForPageLoad(WebDriver driver) {
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   }
	   public void waitForElementLoad(WebDriver driver,WebElement element) {
		   WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));   
		   wait.until(ExpectedConditions.elementToBeClickable( (element)));
	   }
	   public void selectByIndex(WebElement element,int index) {
		   Select sel=new Select( element);
		   sel.deselectByIndex(index );
	   }
	  public void selectByVisibleText(WebElement element,String Text) {
	    Select sel=new Select(element);
	    sel.selectByVisibleText(Text);
	}
	  public void selectByValue(WebElement element,String Text) {
		  Select sel=new Select(element);
		  sel.selectByValue(Text);
	  }
	  public void moveToElement(WebDriver driver,WebElement element) {
		  Actions act=new Actions(driver);
		  act.moveToElement(element).perform();
	  }
	  public void getDoubleClick(WebDriver driver,WebElement element) {
		  Actions act=new Actions(driver);
		  act.doubleClick(element).perform();
	  }
	  public void getContexClick(WebDriver driver,WebElement element) {
		  Actions act=new Actions(driver);
		  act.contextClick(element).perform();
	  }
	  public void getScrollToElement(WebDriver driver,WebElement element ) {
		  Actions act=new Actions(driver);
		  act.scrollToElement(element).perform();
	  }
	  public void SwitchToAlertAndAccept(WebDriver driver) {
		  driver.switchTo().alert().accept();
	  }
	  public void SwitchToAlertAndDismiss(WebDriver driver) {
		  driver.switchTo().alert().dismiss();
	  }
	  
	  public void ScrollByAmount(WebDriver driver, int xAxes, int yAxes) {
		  Actions act=new Actions(driver);
         act.scrollByAmount( xAxes,  yAxes).perform();
	  }
}
