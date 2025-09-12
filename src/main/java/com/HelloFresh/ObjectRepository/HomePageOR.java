package com.HelloFresh.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePageOR {

	public String productName="Chicken Madeira";
	public String restaurantName="North Street Tavern";
	public WebDriver driver=null;
	public HomePageOR(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(linkText = "Restaurants")
	private WebElement restaurantLink;
	
	@FindBy(linkText = "My Orders")
	private WebElement myOrderPageLink;
	
	@FindBy(linkText ="Logout")
	private WebElement logoutBtn;
	
	@FindBy(xpath = "//li/a[text()=' Continental']")
	private WebElement ContinentalTypeResto;
	
	
	public WebElement getContinentalTypeResto() {
		return ContinentalTypeResto;
	}

	public WebElement getOrdernowBtn() 
	{
		WebElement OrdernowBtn = driver.findElement(By.xpath("//a[text()='"+ productName+"'] /ancestor::div[@class='food-item-wrap']//a[text()='Order Now']"));
		return OrdernowBtn;
	}

	public WebElement getRestaurantLink() {
		return restaurantLink;
	}

	public WebElement getMyOrderPageLink() {
		return myOrderPageLink;
	}

	public WebElement getLogoutBtn() {
		return logoutBtn;
	}
	
	public void getLogout()
	{
		logoutBtn.click();
	}
	
	
//	Restaurant Names 
	
	@FindBy(xpath="//a[text()='North Street Tavern']")
	private WebElement featuredRestoName;
	
	public WebElement getfeaturedRestoName() {
//		WebElement featuredRestoName = driver.findElement(By.xpath("//a[text()='"+ restaurantName+"']/ancestor::div[@class='container']"));
		return featuredRestoName;
	}

}
