package com.demoWebShop_objectRepository;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage 
{
	WebDriver driver ;
	 public WelcomePage(WebDriver driver ) 
	{
		this.driver= driver;
		// used to initialize the elements declared under  page factory
		// annotations 
		PageFactory.initElements(driver, this);
	}
	
	
		// login 
		@FindBy(linkText = "Log in")
		 private WebElement loginLink ; 
		
		@FindBy(linkText ="ingoleasmita7@gmail.com")
		private WebElement validUserEmailProfileLink ;
		
		@FindBy(linkText="Register")
		private WebElement registerLink; 
		
		
		public WebElement getRegisterLink()
		{
			return this.registerLink ;
		}
		
		public WebElement getValidUserEmialProfilelink()
		{
			return this.validUserEmailProfileLink;
		}
		public WebElement getLoginLink()
		{
			return this.loginLink ;
		}
		
		// business logic 
		public void clickOnLoginLink()
		{
			loginLink.click();
		}
		
		// business logic 
				public void clickOnRegisterLink()
				{
					registerLink.click();
				}
				
		
		
		
	

}
