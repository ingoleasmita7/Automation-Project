package com.practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DemoDataProvider 
{
	@DataProvider(name ="Students")
	Object getData()
	{
		Object[][] data = new Object[] [] 
		{
			{"Student1","Ram"},
			{"Student2", "sham"},
			{"Student3", "rita"}
		};
		return data; 
	}
	
	@Test(dataProvider = "Students")
	void studentDetails(String student , String name)
	{
		System.out.println("the name of "+ student + " is " + name);
	}

}
