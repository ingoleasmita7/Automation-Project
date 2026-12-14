package com.DemoWebShop.utilities;

import java.io.FileNotFoundException;



import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BaseClass 
{
//	public static WebDriver driver ; 
//	public  static WebDriverUtility wdu;
//	public  static String browserName;
//	public  static  String url;
//	public  static String validMail ;
//	public  static String validPassword ;
//	
	public static  WebDriver driver ; 
	public   WebDriverUtility wdu;
	public   String browserName;
	public  String url;
	public   String validMail ;
	public   String validPassword ;
	
	@BeforeSuite 
	public void cofigBeforeSuite()
	{
		System.out.println("Initializing suite execution");
	}
	
	@BeforeTest 
	public void cofigBeforeTest()
	{
		System.out.println("Initializing test execution");
	}
	
	@BeforeClass (alwaysRun = true) 
	public void cofigBeforeClass() throws FileNotFoundException, IOException
	{
		System.out.println("Initializing test class execution");
		FileUtility fu = new FileUtility();
		 browserName = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "browser");
		 url = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "applicationUrl");
		 validMail = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "email");
		 validPassword = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "password");

	}
	//@Parameters("browserName")
	@BeforeMethod (alwaysRun = true)
	public void cofigBeforeMethod()
	{
		System.out.println("Initializing test method execution");
		// launching the browser	
		if (browserName.contains("chrome")) 
		{
			driver = new ChromeDriver();
			
		} else if (browserName.contains("edge"))
		{
			driver = new EdgeDriver();
		}
		
		else if (browserName.contains("firefox"))
		{
			driver= new FirefoxDriver();
		}
		
		 wdu = new WebDriverUtility(driver);
		 WaitUtility wu = new WaitUtility(driver);
		// maximize the browser
		 wdu.maximizeBrowser(); 
		
		// implicit wait 
		 wu.globalWait(10);
		
		// navigate to application 
		wdu.openApp(url); 
	}
	
	@AfterMethod (alwaysRun = true)
	public void cofigAfterMethod()
	{
		System.out.println("Terminating test method execution");
		// quit browser
		wdu.quitBrowser();
	}
	
	@AfterClass
	public void cofigAfterClass()
	{
		System.out.println("Terminating test class execution");
	}
	
	@AfterTest
	public void cofigAfterTest()
	{
		System.out.println("Terminating test  execution");
	}
	
	@AfterSuite
	public void cofigAfterSuite()
	{
		System.out.println("Terminating suite execution");
	}
	
	@Test
	public void testMethod()
	{
		System.out.println("test method executing");
	}
	 

}
