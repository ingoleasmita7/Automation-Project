package com.practice;

import org.testng.annotations.Test;

public class TestClass1 extends SampleBaseClass2
{
	@Test
	public void testMethod() throws InterruptedException 
	{
		driver.get("https://www.amazon.in/");
		Thread.sleep(3000);
	}

}
