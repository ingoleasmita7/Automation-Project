package com.DemoWebShop.utilities;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenerImplementation implements ITestListener
{

	@Override
	public void onFinish(ITestContext context) 
	{
		Reporter.log(context.getName() + " Test execution finished", true);
	}

	@Override
	public void onStart(ITestContext context) 
	{
		Reporter.log(context.getName() + " Test execution started", true);
	}

	@Override
	public void onTestFailure(ITestResult result) 
	{
		Reporter.log(result.getName() + " Test failed", true);
		try
		{
			ScreenshotUtility.takeScreenshot(result.getName());
		}
		catch(IOException e)
		{
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) 
	{	
		Reporter.log(result.getName() + " Test skipped", true);
	}

	@Override
	public void onTestStart(ITestResult result) 
	{
		Reporter.log( result.getName()+ " Test started", true);
	}

	@Override
	public void onTestSuccess(ITestResult result)
	{
		Reporter.log(result.getName() + " Test passed", true);
		
	}
	

}
