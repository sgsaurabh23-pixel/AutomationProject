package com.qa.demoshop.utilities;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

import com.qa.demoshop.constants.FrameworkConstants;

public class WaitStrategy {
	private FluentWait<WebDriver> fluentWait;

	public WaitStrategy(WebDriver driver) {
		fluentWait = new FluentWait<WebDriver>(driver)
				.withTimeout(Duration.ofSeconds(FrameworkConstants.MED_WAIT_PERIOD))
				.pollingEvery(Duration.ofSeconds(FrameworkConstants.POLLING_WAIT_PERIOD))
				.ignoring(NoSuchElementException.class).ignoring(StaleElementReferenceException.class);
	}
	public WebElement waitForElementPresence(By locator) {
		return fluentWait.until(ExpectedConditions.presenceOfElementLocated(locator));
	}
	public WebElement waitForVisibleElement(By locator) {
		return fluentWait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	public Alert waitForAlertPresence() {
		return fluentWait.until(ExpectedConditions.alertIsPresent());
	}
	public Boolean waitForUrlContains(String expectedUrl) {
		return fluentWait.until(ExpectedConditions.urlContains(expectedUrl));
	}
	public Boolean waitForTitleContains(String expectedTitle) {
		return fluentWait.until(ExpectedConditions.titleContains(expectedTitle));
	}

}
