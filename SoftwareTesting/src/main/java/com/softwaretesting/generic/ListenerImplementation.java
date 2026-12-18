package com.softwaretesting.generic;

import java.io.IOException;

import org.testng.ITestListener;
import org.testng.ITestResult;

/** Takes a screenshot whenever a test method fails. */
public class ListenerImplementation implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			Utility.takeScreenshot(BaseClass.driver, result.getName());
		} catch (IOException e) {
			System.err.println("Could not save the screenshot: " + e.getMessage());
		}
	}

}
