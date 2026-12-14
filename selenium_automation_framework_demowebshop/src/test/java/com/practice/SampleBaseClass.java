package com.practice;


import org.testng.annotations.AfterClass;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SampleBaseClass
{
	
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
	
	@BeforeClass  
	public void cofigBeforeClass()
	{
		System.out.println("Initializing test class execution");
	}
	
	@BeforeMethod 
	public void cofigBeforeMethod()
	{
		System.out.println("Initializing test method execution");
	}
	
	@AfterMethod 
	public void cofigAfterMethod()
	{
		System.out.println("Terminating test method execution");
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
