package com.demoWebShop_objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage
{
		WebDriver driver ;
		public LoginPage (WebDriver driver )
		{
			this.driver = driver;
			PageFactory.initElements(driver, this);
		}
		
		
		@FindBy(linkText = "Log in")
		 private WebElement loginLink ; 
		
		public WebElement getLoginLink()
		{
			return this.loginLink ;
		}
		
		// business logic 
		public void clickOnLoginLink()
		{
			loginLink.click();
		}
		
		        // email 
	         	@FindBy(id ="Email")
	        	private WebElement emailTextField ;
		
	        	 // password 
				@FindBy(id ="Password")
				private WebElement passwordTextField ;
				
				//  click on login button  
				@FindBy(css = "[value ='Log in']")
				private WebElement loginButton ;
				
				// getter methods
				public WebElement getEmailTextField ()
				{
					return emailTextField;
				}
				
				public WebElement getPasswordTextField ()
				{
					return this.passwordTextField;
				}
				
				public WebElement getLoginButton ()
				{
					return this.loginButton;
				}
				
	
				// business logic 
				public void loginAsValidUser(String validMail, String validPassword )
				{
					emailTextField.sendKeys(validMail);
					passwordTextField.sendKeys(validPassword);
					loginButton.click();
					
				}
				
				
}
