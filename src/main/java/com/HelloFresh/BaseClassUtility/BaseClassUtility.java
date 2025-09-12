package com.HelloFresh.BaseClassUtility;

import java.io.IOException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import com.HelloFresh.FileUtility.FileUtility;
import com.HelloFresh.ObjectRepository.HomePageOR;
import com.HelloFresh.ObjectRepository.LoginPageOR;
import com.HelloFresh.WebDriverUtility.WebDriverUtility;

public class BaseClassUtility {
	public WebDriver driver=null;
	public static WebDriver sdriver=null;

	@BeforeSuite
	public void configBeforeSuite()
	{
		System.out.println("Get DB CONNECTION");
	}
	
	@BeforeClass
	public void configBeforeClass() throws IOException
	{
		FileUtility fu=new FileUtility();
		String BROWSER = fu.getDataFromProperties("browser");
		if(BROWSER.equals("chrome"))
		{
			driver= new ChromeDriver();
		}
		
		else if(BROWSER.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		
		else if(BROWSER.equals("edge"))
		{
			driver =new EdgeDriver();
		}
		else
		{
			driver =new ChromeDriver();
		}
		sdriver=driver;
		WebDriverUtility wu=new WebDriverUtility();
	    wu.waitForPageLoad(driver);
	   wu.getMaximize(driver);
	  
		driver.get(fu.getDataFromProperties("url"));
		
	}
	
	@BeforeMethod
	public void configBeforeMethod() throws IOException
	{	LoginPageOR lp=new LoginPageOR(driver);
		lp.getLogin();
	}
	
	@AfterMethod
	public void configAfterMethod()
	{
		HomePageOR hp=new HomePageOR(driver);
		hp.getLogout();
	}
	
	@AfterClass
	public void configAfterClass()
	{
		driver.close();
	}
	
	
	
	@AfterSuite
	public void configAfterSuite()
	{
		System.out.println("Close the database connection");
	}
	
}
