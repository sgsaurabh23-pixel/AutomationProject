package com.qa.demoshop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.aventstack.chaintest.plugins.ChainTestListener;

public class RegisterUserPage extends BasePage {

	private By genderLocator(String gender) {
		return By.xpath("//input[@id='gender-" + gender + "']");
	}

	final private By logout = By.xpath("//a[@href='/logout']");
	final private By fnTf = By.id("FirstName");
	final private By lnTf = By.id("LastName");
	final private By emailTf = By.id("Email");
	final private By pswTf = By.id("Password");
	final private By confirmPswTf = By.id("ConfirmPassword");
	final private By registerBtn = By.id("register-button");
	final private By registerConfirmMsg = By.xpath("//div[@class='result']");

	public RegisterUserPage(WebDriver driver) {
		super(driver);
	}

	public String registerUser(String gender, String fn, String ln, String email, String psw) {
		ChainTestListener.log("registerUser() Execution started");

		elementActions.clickOnElement(genderLocator(gender));
		Reporter.log("The selected gener is :" + gender, true);
		elementActions.enterValue(fnTf, fn);
		Reporter.log("The entered first name  is :" + "\t" + fn, true);
		elementActions.enterValue(lnTf, ln);
		Reporter.log("The entered last name  is :" + "\t" + ln, true);
		elementActions.enterValue(emailTf, email);
		Reporter.log("The entered email is :" + "\t" + email, true);
		elementActions.enterValue(pswTf, psw);
		Reporter.log("The entered password is :" + "\t" + psw, true);
		elementActions.enterValue(confirmPswTf, psw);
		Reporter.log("The entered confirm password is :" + "\t" + psw, true);
		elementActions.clickOnElement(registerBtn);
		return elementActions.fetchElementText(registerConfirmMsg);
	}

	public String validateRegisterPageURL() {
		ChainTestListener.log("validateRegisterPageURL() Execution started");

		return driverActions.getPageUrl();
	}

	public void logout() {
		ChainTestListener.log("logout() Execution started");

		elementActions.clickOnElement(logout);// welcomePage
	}

}
