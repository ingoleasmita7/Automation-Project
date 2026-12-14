package com.DemoWebShop.utilities;

import java.time.LocalDateTime;


import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility 
{
	// generate random num 
	public int getRandomNum()
	{
		Random  random = new Random();
		return random.nextInt(999);
	}

	// create timestamp 
	public String getTimeStamp ()
	{
		 return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddhhmmss"));
		
	} 
}
