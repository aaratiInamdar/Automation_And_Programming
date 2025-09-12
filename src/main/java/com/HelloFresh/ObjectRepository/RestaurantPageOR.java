package com.HelloFresh.ObjectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RestaurantPageOR {
	
public WebDriver driver=null;
 public String restoName="Highlands Bar & Grill";
 public String dishName="Chicken Madeira";
 
	public RestaurantPageOR(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="")
	private WebElement restourantName;
	public WebElement getRestourantName() {
		driver.findElement(By.xpath("//a[text()='"+restoName+"']/ancestor::div[@class='entry-dscr']"));
		return restourantName;
	}
	
	public WebElement getaddToCartBtn() {
		WebElement addToCartBtn = driver.findElement(By.xpath("//a[text()='"+ dishName+"']/ancestor::div[@class='food-item']//input[@value='Merge_Integer_Arrays To Cart']"));
		return addToCartBtn;
	}
	
	@FindBy(xpath="//a[text()='Checkout']")
	private WebElement checkoutBtn;
	
	public WebElement getCheckoutBtn() {
		return checkoutBtn;
	}

	@FindBy(xpath="//i[@class='fa fa-trash pull-right']")
	private WebElement deleteBtn;

	public WebElement getDeleteBtn() {
		return deleteBtn;
	}

	public WebElement getQuantityBox() {
		
		WebElement quantityBox = driver.findElement(By.xpath("//a[text()='"+dishName+"']/ancestor::div[@class='food-item']//input[@name='quantity']"));
		return quantityBox;
	}


	
	


}
