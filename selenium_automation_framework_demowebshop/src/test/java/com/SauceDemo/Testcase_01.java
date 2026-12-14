package com.SauceDemo;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Reporter;

import com.DemoWebShop.utilities.JavaUtility;

public class Testcase_01
{
	public static void main(String[] args) throws InterruptedException, IOException 
	{
		// launch the browser
		WebDriver driver = new ChromeDriver();
		 Thread.sleep(3000); 
		//navigate to application 
		driver.get("https://www.saucedemo.com/");
		 Thread.sleep(3000); 
		//maximize the browser window 
		driver.manage().window().maximize();
		 Thread.sleep(3000); 
		// enter an invalid username and password 
		driver.findElement(By.id("user-name")).sendKeys("asmita");
		 Thread.sleep(3000); 
		driver.findElement(By.id("password")).sendKeys("asmita1234");
		 Thread.sleep(3000); 
		driver.findElement(By.id("login-button")).click();
		 Thread.sleep(3000); 
		
		
		//Verify that the error message is visible and capture a screenshot.
		
		WebElement errorMsg = driver.findElement(By.cssSelector("h3[data-test='error']")); 
		//WebElement errorMsg = driver.findElement(By.className("error-message-container error"));
		 Thread.sleep(3000); 
		 
		 if(errorMsg.isDisplayed())
		 { 
			 JavaUtility ju = new JavaUtility();
			 System.out.println("User is not logeed in ");
     	   TakesScreenshot ts = (TakesScreenshot) driver;
     	    File src = ts.getScreenshotAs(OutputType.FILE); 
	    	    File trg = new File("./FailureScrrenShots/ss"+ju.getTimeStamp()+".png");
	    	    FileHandler.copy(src,trg); 
			 //Reporter.log("test case is fail", true);
		 }
		 
		 else 
		 {
			 Reporter.log("test case is pass",true);
		 }
		 Thread.sleep(3000); 
		 
		 //Clear the username and password fields.
		 WebElement username = driver.findElement(By.id("user-name"));
//		 username.clear();
//		 Thread.sleep(3000); 
		 
		  WebElement password = driver.findElement(By.className("input_error form_input"));
//		  password.clear(); 
//		 Thread.sleep(3000); 
//		 
		 username.clear();
		 password.clear();
		 
		 //	Enter standard_user and secret_sauce, then click Login.
		 driver.findElement(By.id("user-name")).sendKeys("standard_user");
		 Thread.sleep(3000); 
		 driver.findElement(By.id("password")).sendKeys("secret_sauce");
		 Thread.sleep(3000); 
		 driver.findElement(By.id("login-button")).click();
		 Thread.sleep(3000); 
		 
		 //Verify the Products heading.
		 WebElement headingPage = driver.findElement(By.className("app_logo"));
		 
		 if(headingPage.isDisplayed())
		 {
			 Reporter.log("The Products heading is displayed.");
		 }
		 
		 else 
		 {
			 Reporter.log("The Products heading is not displayed.");
		 }
		 
		 //Retrieve the product names and prices using findElements().
		 
		 
	}

}
