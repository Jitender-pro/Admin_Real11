package com.admin.pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver ldriver;
	public LoginPage(WebDriver rdriver)
	{
		ldriver = rdriver;
		PageFactory.initElements(rdriver, this);
	}
	
	@FindBy(xpath ="//input[@name='email']")
    WebElement emailId;

	@FindBy(xpath ="//input[@name='password']")
    WebElement password;
 
	@FindBy(xpath ="//button[@class='px-4 btn btn-primary']")
    WebElement clickOnLogin;
	
	@FindBy(xpath ="//ol[@class='breadcrumb']//li[1]")
    WebElement userName;
	
	@FindBy(xpath ="//ul[@class='ml-auto navbar-nav']/li/a/img")
    WebElement clickOnProfileBtn;
	
	@FindBy(xpath ="//button[@class='dropdown-item'][1]")
    WebElement logoutBtn;
	
	 @FindBy(id = "//div[@class='alert alert-danger fade show']") 
	 WebElement loginErrorMessage;
    
    
    
	

	 public void enterEmailId(String enterEmailid) {
		 emailId.clear();
	     emailId.sendKeys(enterEmailid);
	    
	 }

	public void enterPassword(String enterPassword) {
		password.clear();
		password.sendKeys(enterPassword);
		
	}

	public void clickOnLoginButton() {
		clickOnLogin.click();
		
		
	}
	
	public String getUserName()
	{
		String text =userName.getText();
		return text;
	}
	
	public void clickOnProfileIcon() {
		clickOnProfileBtn.click();
		
	}
	
	public void clickOnLogoutButton() {
		logoutBtn.click();
				
	}


}
