package com.Framework.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	WebDriver driver;

	// Create Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	@FindBy(id = "log_email")
	WebElement email;

	@FindBy(name = "log_password")
	WebElement password;

	@FindBy(xpath = "//input[@name='log_submit']")
	WebElement loginbtn;

	// Create Method
	public void Easy_Cal(String uname, String pass) {
		email.sendKeys(uname);
		password.sendKeys(pass);
		loginbtn.click();

	}

}



