package com.practice;

import org.testng.annotations.Test;

public class TestClass2 extends SampleBaseClass2
{
	@Test
	public void testMethod2() throws InterruptedException
	{
		driver.get("https://www.flipkart.com/");
		Thread.sleep(3000); 
	}
	

}
