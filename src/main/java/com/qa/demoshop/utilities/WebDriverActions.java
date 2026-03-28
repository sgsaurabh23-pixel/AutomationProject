package com.qa.demoshop.utilities;

import org.openqa.selenium.WebDriver;

public class WebDriverActions extends BaseUtility {

	public WebDriverActions(WebDriver driver) {
		super(driver);
	}

	public void enterUrl(String url) {
		driver.get(url);
	}

	public String getPageUrl() {
		return driver.getCurrentUrl();
	}

	public String getPageTitle() {
		return driver.getTitle();
	}

	public String getPageSource() {
		return driver.getPageSource();
	}

	public void maximizeBrowser() {
		driver.manage().window().maximize();
	}

	public void minimizeBrowser() {
		driver.manage().window().minimize();
	}

	public void fullscreenBrowser() {
		driver.manage().window().fullscreen();
	}

	public void closeBrowser() {
		driver.close();
	}

	public void teardownBrowser() {
		driver.quit();
	}

}
