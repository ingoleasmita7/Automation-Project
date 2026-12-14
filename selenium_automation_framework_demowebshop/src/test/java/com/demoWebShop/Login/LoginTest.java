package com.demoWebShop.Login;

import java.io.File;



import java.io.FileInputStream;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;


import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.DemoWebShop.utilities.BaseClass;
import com.DemoWebShop.utilities.FileUtility;
import com.DemoWebShop.utilities.FrameWorkConstants;
import com.DemoWebShop.utilities.JavaUtility;
import com.DemoWebShop.utilities.ListenerImplementation;
import com.DemoWebShop.utilities.WaitUtility;
import com.DemoWebShop.utilities.WebDriverUtility;
import com.demoWebShop_objectRepository.LoginPage;
import com.demoWebShop_objectRepository.WelcomePage;

@Listeners(ListenerImplementation.class)
public class LoginTest extends BaseClass 
{
	@Test(groups = "Smoke")
	public void loginAsValidUser()  throws FileNotFoundException, IOException 
	{
	//public static void main(String[] args) throws FileNotFoundException, IOException
	
		// read the data from properties file 
		FileUtility fu = new FileUtility();
		JavaUtility ju = new JavaUtility();
		WelcomePage wp = new WelcomePage(driver);
		LoginPage lp = new LoginPage(driver);
		
		// click on login 
		wp.clickOnLoginLink();
		
		// login as user 
		lp.loginAsValidUser(validMail, validPassword);
		
//		String browserName = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"browser");
//		String url = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"applicationUrl");
//		String validMail = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"email");
//		String validPassword = fu.readKeyValue(FrameWorkConstants.propertyFilePath,"password"); 
//		
		
		
//		WebDriver driver = null ;
//		
//		if (browserName.contains("chrome")) 
//		{
//			driver = new ChromeDriver();
//			
//		} else if (browserName.contains("edge"))
//		{
//			driver = new EdgeDriver();
//		}
//		
//		else if (browserName.contains("firefox"))
//		{
//			driver= new FirefoxDriver();
//		}
//		
//		WebDriverUtility wu = new WebDriverUtility(driver);
//		WaitUtility wtu = new WaitUtility(driver);
////		WelcomePage wp = new WelcomePage(driver);
////		LoginPage lp = new LoginPage(driver);
//		
//		wu.maximizeBrowser();
//		wtu.globalWait(10);
//		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//		wu.openApp(url);
//		
//		
//		//2 . click on register 
//		wp.clickOnLoginLink();
//		//driver.findElement(By.linkText("Log in")).click();
//	     lp.loginAsValidUser(validMail, validPassword); 
//		// 3. enter details 
////		driver.findElement(By.id("Email")).sendKeys(validMail);
////		driver.findElement(By.id("Password")).sendKeys(validPassword);
////		driver.findElement(By.id("RememberMe")).click();
////		driver.findElement(By.cssSelector("[class='button-1 login-button']")).click();
////		
//		// verify user is in log in or not 
//	     if (wp.getValidUserEmialProfilelink().isDisplayed())
//	     {
//	    	 System.out.println("test case is pass ");
//	     }
//		 WebElement LoginMessage = driver.findElement(By.linkText("ingoleasmita7@gmail.com"));
//	      if(LoginMessage.isDisplayed())
//	      {
//	    	  System.out.println("User is log in ");
//	      }
		
		// verify if the user is able to login successfully 
		Assert.assertTrue(wp.getValidUserEmialProfilelink().isDisplayed());
		Reporter.log("test case is pass", true);
		
//				if (wp.getValidUserEmialProfilelink().isDisplayed())
//				{
//					System.out.println("test is pass");
//				}
//				
//	      else 
//	      {
//	    	  System.out.println("User is not logeed in ");
//	    	   TakesScreenshot ts = (TakesScreenshot) driver;
//	    	    File src = ts.getScreenshotAs(OutputType.FILE);
//	    	    
//	    	    File trg = new File("./FailureScrrenShots/ss"+ju.getTimeStamp()+".png");
//	    	    FileHandler.copy(src,trg); 
//	      }
//		
		//wu.quitBrowser();
	}

}
