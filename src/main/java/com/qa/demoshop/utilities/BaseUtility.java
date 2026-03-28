package com.qa.demoshop.utilities;

import org.openqa.selenium.WebDriver;

public class BaseUtility {
	protected WebDriver driver;
	protected WaitStrategy waitStrategy;
	public BaseUtility(WebDriver driver) {
		this.driver= driver;
		waitStrategy = new WaitStrategy(driver);
	}
}
