package com.qa.demoshop.factory;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
public class DriverOptions {
//Chrome/FIrefox/edge-headless,private

	public static ChromeOptions getChromeOptions(Boolean headLess, Boolean privateMode) {
		ChromeOptions cOpts = new ChromeOptions();
		if (headLess) {
			cOpts.addArguments("--headless");
		}
		if (privateMode) {
			cOpts.addArguments("--incognito");
		}
		return cOpts;
	}
	public static FirefoxOptions getFirefoxOptions(Boolean headLess, Boolean privateMode) {
		FirefoxOptions fOpts = new FirefoxOptions();
		if (headLess) {
			fOpts.addArguments("--headless");
		}
		if (privateMode) {
			fOpts.addArguments("--incognito");
		}
		return fOpts;
	}
	public static EdgeOptions getEdgeOptions(Boolean headLess, Boolean privateMode) {
		EdgeOptions eOpts = new EdgeOptions();
		if (headLess) {
			eOpts.addArguments("--headless");
		}
		if (privateMode) {
			eOpts.addArguments("--incognito");
		}
		return eOpts;
	}

}
