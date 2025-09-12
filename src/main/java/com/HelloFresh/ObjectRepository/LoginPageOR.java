package com.HelloFresh.ObjectRepository;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.HelloFresh.FileUtility.FileUtility;

public class LoginPageOR {

	
	WebDriver driver=null;
	FileUtility fu=new FileUtility(); 
	public LoginPageOR(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(linkText ="Login")
	private WebElement loginLink;
	
	public WebElement getLoginLink() {
		return loginLink;
	}


	@FindBy(name="username")
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(xpath="//input[@value='Login']")
	private WebElement loginBtn;
	
	@FindBy(xpath ="//a[text()=' Create an account']")
	private WebElement createAcc;
	
	
	
	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getCreateAcc() {
		return createAcc;
	}
	
	public void getLogin() throws IOException
	{
		loginLink.click();
		String UN = fu.getDataFromProperties("username");
		username.sendKeys(UN);
		String PWD = fu.getDataFromProperties("password");
		password.sendKeys(PWD);
		loginBtn.click();
	}
	
}
