package com.qa.demoshop.utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.qa.demoshop.validation.ValidationHelper;

public class WebelementActions extends BaseUtility {
	public WebelementActions(WebDriver driver) {
		super(driver);
	}

	public WebElement getElement(By locator) {
		ValidationHelper.validateLocator(locator, "getElement");
		return waitStrategy.waitForVisibleElement(locator);
	}

	public void clickOnElement(By locator) {
		ValidationHelper.validateLocator(locator, "clickOnElement");
		getElement(locator).click();
	}

	public void clearValue(By locator) {
		ValidationHelper.validateLocator(locator, "clearValue");
		getElement(locator).clear();
	}

	public void enterValue(By locator, String value) {
		ValidationHelper.validateLocator(locator, "enterValue");
		ValidationHelper.validateString(value, "enterValue");
		clearValue(locator);
		getElement(locator).sendKeys(value);
	}

	public String fetchElementText(By locator) {
		ValidationHelper.validateLocator(locator, "fetchElementText");
		return getElement(locator).getText();
	}

	public Boolean elementDisplayedOnUi(By locator) {
		ValidationHelper.validateLocator(locator, "elementDisplayedOnUi");
		return getElement(locator).isDisplayed();
	}

}
