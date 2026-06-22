package com.Framework.Pages;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import utility.BrowseFactory;
import utility.ConfigDataProvider;
import utility.ExcelDataProvider;
import utility.Helper;

public class BaseClass {
	public WebDriver driver;
	public utility.ExcelDataProvider excel;
	public ConfigDataProvider config;

	@BeforeSuite
	public void SetUp() {
		excel = new ExcelDataProvider();
		config = new ConfigDataProvider();
	}

	@BeforeClass
	public void BrowserTest() {
		driver = BrowseFactory.BrowserOptions(driver, config.getBrowser(), config.getAppURL());
	}

	@AfterClass
	public void tearDown() {
		BrowseFactory.quitBrowser(driver);
	}

	@AfterMethod
	public void tearDownMethod(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			Helper.capturedScreenShot(driver);
		}

	}

}
