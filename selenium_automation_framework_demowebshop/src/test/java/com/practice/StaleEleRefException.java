package com.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleEleRefException 
{
	public static void main(String[] args) throws InterruptedException 
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
		driver.get("https://www.google.com/");
		Thread.sleep(3000);
		
		  WebElement searchTextField = driver.findElement(By.id("ti6dpd")); 
		  searchTextField.sendKeys("apple");
		  Thread.sleep(3000);
//		  
//		  driver.navigate().refresh();
//		  driver.findElement(By.id("ti6dpd")).sendKeys("apple"); 
//		  Thread.sleep(3000);
		  
		  driver.navigate().refresh();
		  searchTextField.sendKeys("apple"); 
		  
	}

}
