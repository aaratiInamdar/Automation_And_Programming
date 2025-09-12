package com.HelloFresh.ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateAnAccPageOR {

	
	public WebDriver driver=null;
	
	public CreateAnAccPageOR(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="username")
	private WebElement usernameTextField;
	
	@FindBy(name="firstname")
	private WebElement firstNameTextField;
	
	@FindBy(name="lastname")
	private WebElement lastNameTextField;
	
	@FindBy(id="exampleInputEmail1")
	private WebElement mailIdTextField;
	
	public WebElement getUsernameTextField() {
		return usernameTextField;
	}

	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}

	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}

	public WebElement getMailIdTextField() {
		return mailIdTextField;
	}

	public WebElement getPhoneNoTextField() {
		return phoneNoTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getConfirmPwdTextField() {
		return confirmPwdTextField;
	}

	public WebElement getDeliveryAddressTextField() {
		return deliveryAddressTextField;
	}

	public WebElement getRegisterBtn() {
		return registerBtn;
	}

	@FindBy(id="example-tel-input-3")
	private WebElement phoneNoTextField;
	
	@FindBy(id="exampleInputPassword1")
	private WebElement passwordTextField;
	
	@FindBy(id="exampleInputPassword2")
	private WebElement confirmPwdTextField;
	
	@FindBy(id="exampleTextarea")
	private WebElement deliveryAddressTextField;
	
	@FindBy(xpath="//input[@name='submit']")
	private WebElement registerBtn;
}
