package com.qa.demoshop.pageobjects;

import org.openqa.selenium.WebDriver;

import com.qa.demoshop.utilities.WebDriverActions;
import com.qa.demoshop.utilities.WebelementActions;

public class BasePage {
	protected WebDriver driver;
	protected WebDriverActions driverActions;
	protected WebelementActions elementActions;
	public BasePage(WebDriver driver) {
		this.driver = driver;
		driverActions = new WebDriverActions(driver);
		elementActions = new WebelementActions(driver);
	}
}
