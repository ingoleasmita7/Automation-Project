package com_demowebshop_register;

import java.io.File;
import java.io.FileInputStream;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.codec.language.bm.Rule.RPattern;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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
import com.DemoWebShop.utilities.DataProviderImplementation;
import com.DemoWebShop.utilities.ExcelUtility;
import com.DemoWebShop.utilities.FileUtility;
import com.DemoWebShop.utilities.FrameWorkConstants;
import com.DemoWebShop.utilities.JavaUtility;
import com.DemoWebShop.utilities.ListenerImplementation;
import com.DemoWebShop.utilities.WaitUtility;
import com.DemoWebShop.utilities.WebDriverUtility;
import com.demoWebShop_objectRepository.LoginPage;
import com.demoWebShop_objectRepository.RegisterPage;
import com.demoWebShop_objectRepository.RegisterResultPage;
import com.demoWebShop_objectRepository.WelcomePage;

@Listeners(ListenerImplementation.class)
public class RegisterTest extends BaseClass
{
	@Test (groups = {"Smoke", "Regression"})
	public void registerAsNewUser() throws FileNotFoundException, IOException 
	//public static void main(String[] args) throws FileNotFoundException, IOException 
	{
		JavaUtility ju = new JavaUtility();

//		// read the data from properties file
//		FileUtility fu = new FileUtility();
//		String browserName = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "browser");
//		String url = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "applicationUrl");
//		String validMail = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "email");
//		String validPassword = fu.readKeyValue(FrameWorkConstants.propertyFilePath, "password");

		// READ THE DATA FROM EXCEL FILE
		ExcelUtility eu = new ExcelUtility();
		String gender = eu.readCellValue("Sheet1", 1, 0);
		String firstName = eu.readCellValue("Sheet1", 1, 1);
		String lastName = eu.readCellValue("Sheet1", 1, 2);
		String emailA = eu.readCellValue("Sheet1", 1, 3);
		String emailB = eu.readCellValue("Sheet1", 1, 4);
		String password = eu.readCellValue("Sheet1", 1, 5);

		WelcomePage wp = new WelcomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		
		RegisterResultPage rrp = new RegisterResultPage(driver);
		wp.clickOnRegisterLink();
		rp.registerAsNewUser(gender, firstName, lastName, emailA, emailB, password); 
//				XSSFWorkbook workbook = new XSSFWorkbook(new FileInputStream("./src/test/resources/Test_Specific_Data/Test_Data.xlsx"));
//				XSSFSheet sheet = workbook.getSheet("Sheet1");
//				XSSFRow row = sheet.getRow(1);
//				String gender = row.getCell(0).getStringCellValue();
//				String firstName = row.getCell(1).getStringCellValue();
//				String lastName = row.getCell(2).getStringCellValue();
//				String emailA = row.getCell(3).getStringCellValue();
//				String emailB = row.getCell(4).getStringCellValue();
//				String password = row.getCell(5).getStringCellValue();

		// workbook.close();

//		WebDriver driver = null;
//
//		if (browserName.contains("chrome")) {
//			driver = new ChromeDriver();
//
//		} else if (browserName.contains("edge")) {
//			driver = new EdgeDriver();
//		}
//
//		else if (browserName.contains("firefox")) {
//			driver = new FirefoxDriver();
//		}
//
//		WebDriverUtility wu = new WebDriverUtility(driver);
//		WaitUtility wtu = new WaitUtility(driver);
//		WelcomePage wp = new WelcomePage(driver);
//		RegisterPage rp = new RegisterPage(driver);
//		RegisterResultPage rrp = new RegisterResultPage(driver);
//		wu.maximizeBrowser();
//		// driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
//		wtu.globalWait(10);
//		wu.openApp(url);
//		// driver.get(url);
//		// 2 . click on register
//		// driver.findElement(By.linkText("Register")).click();
//		wp.clickOnRegisterLink();
//
//		// 3. Enter personal details
//		rp.registerAsNewUser(gender, firstName, lastName, emailA, emailB, password);
//		if (gender.contains("male")) 
//		{
//			driver.findElement(By.id("gender-male")).click();
//		}
//		else 
//		{
//			driver.findElement(By.id("gender-female")).click();
//		}
//		driver.findElement(By.id("FirstName")).sendKeys(firstName);
//		driver.findElement(By.id("LastName")).sendKeys(lastName);
//		driver.findElement(By.id("Email")).sendKeys(emailA +ju.getRandomNum()+ emailB);
//		driver.findElement(By.id("Password")).sendKeys(password);
//		driver.findElement(By.id("ConfirmPassword")).sendKeys(password);
//		driver.findElement(By.id("register-button")).click(); 
//		
		// 4. verify user is registered or not
		Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());
		//Reporter.log("test case is pass" , true);
		
		//WebElement confirmRegisterMessage = driver
			//	.findElement(By.xpath("//div[contains(text(),'Your registration completed')]"));
//		if (rrp.getRegistrationSuccessMessage().isDisplayed()) {
//			System.out.println("Test case is pass");
//		}
//
//	else {
//			System.out.println("Test case is not  pass");
//			TakesScreenshot ts = (TakesScreenshot) driver;
//			File src = ts.getScreenshotAs(OutputType.FILE);
//
//			File trg = new File("./FailureScrrenShots/ss" + ju.getTimeStamp() + ".png");
//			FileHandler.copy(src, trg);
//		}

		//wu.quitBrowser();
		
	}
	
	@Test(dataProvider = "RegistrationData", dataProviderClass= DataProviderImplementation.class )
	public void registerAsMultipleNewUser(String gender, String firstName, String lastName, String emailA, String emailB, String password)
	{
		JavaUtility ju = new JavaUtility();
		WelcomePage wp = new WelcomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		
		RegisterResultPage rrp = new RegisterResultPage(driver);
		wp.clickOnRegisterLink();
		rp.registerAsNewUser(gender, firstName, lastName, emailA, emailB, password); 
		
		// 4. verify user is registered or not
				Assert.assertTrue(rrp.getRegistrationSuccessMessage().isDisplayed());

	}

}
