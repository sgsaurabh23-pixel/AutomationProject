package com.qa.demoshop.factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Reporter;

import com.qa.demoshop.errors.ErrorMessages;
import com.qa.demoshop.exceptions.FrameworkExceptions;

public class DriverManager {
//	private WebDriver driver;
	static ThreadLocal<WebDriver> threadDriver = new ThreadLocal();

	public WebDriver initDriver(String browserName,Boolean headLess,Boolean privateMode) {

		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			ChromeOptions cOpts = DriverOptions.getChromeOptions(headLess, privateMode);
			threadDriver.set(new ChromeDriver(cOpts));
			break;
		case "firefox":
			FirefoxOptions fOpts = DriverOptions.getFirefoxOptions(headLess, privateMode);
			threadDriver.set(new FirefoxDriver(fOpts));
			break;
		case "edge":
			EdgeOptions eOpts = DriverOptions.getEdgeOptions(headLess, privateMode);
			threadDriver.set(new EdgeDriver(eOpts));
			break;
		default:
			Reporter.log(browserName + ErrorMessages.browserErrorMsg, true);
			throw new FrameworkExceptions(
					"You have passed invlid browser " + "\n" + "\t" + "It supports only CHROME/EDGE/FIREFOX");
		}
		return getDriver();
	}

	public static WebDriver getDriver() {
		return threadDriver.get();
	}
}
