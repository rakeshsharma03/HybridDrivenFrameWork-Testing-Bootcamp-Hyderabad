package com.Framework.TestCase;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.Framework.Pages.BaseClass;
import com.Framework.Pages.LoginPage;

import utility.ExcelDataProvider;

public class LoginEasyCalculationTest extends BaseClass {
	@Test
	public void loginApp() throws Exception {
	
		ExcelDataProvider excel = new ExcelDataProvider();
		excel.getStringData("Sheet1", 0, 0);

		LoginPage sheet1 = PageFactory.initElements(driver, LoginPage.class);
		sheet1.Easy_Cal(excel.getStringData("Sheet1", 0, 0), excel.getStringData("Sheet1", 0, 1));
		Thread.sleep(3000);

	}

}
