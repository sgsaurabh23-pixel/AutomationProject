package com.qa.demoshop.base;

import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.demoshop.factory.DriverManager;
import com.qa.demoshop.pageobjects.RegisterUserPage;
import com.qa.demoshop.pageobjects.WelcomePage;
import com.qa.demoshop.utilities.ReadConfigProperty;
import com.qa.demoshop.utilities.ScreenshotUtility;
import com.qa.demoshop.utilities.WebDriverActions;

@Listeners(ChainTestListener.class)
public class BaseTest {
	protected WebDriver driver;
	private DriverManager manager;
	protected WebDriverActions driverActions;
	protected WelcomePage welcomePg;
	protected RegisterUserPage registerUserPg;
	protected ReadConfigProperty rcp;

	@Parameters({ "browserNameXml", "headlessXml", "privateXml" }) // test-xml
	@BeforeClass
	public void launchBrowser(String browserNameXml, String headlessXml, String privateXml) {
		ChainTestListener.log("Launch Browser method started execution");
		rcp = new ReadConfigProperty();
		ChainTestListener.log("ReadConfig is initiated");
		manager = new DriverManager();
		ChainTestListener.log("DriverManager is initiated");

		String browser = System.getProperty("browser", browserNameXml);
		String headless = System.getProperty("headless", headlessXml);
		String privatemode = System.getProperty("private", privateXml);

		if (browserNameXml != null) {
			rcp.prop.setProperty("browserName", browser);
		}
		if (headlessXml != null) {
			rcp.prop.setProperty("headLess", headless);
		}
		if (browserNameXml != null) {
			rcp.prop.setProperty("private", privatemode);
		}
		
		boolean headLess = Boolean.parseBoolean(rcp.getProperty("headLess"));
		boolean privateMode = Boolean.parseBoolean(rcp.getProperty("private"));

		driver = manager.initDriver(rcp.getProperty("browserName"), headLess, privateMode);
		driverActions = new WebDriverActions(driver);
		driverActions.enterUrl(rcp.getProperty("testUrl"));
		welcomePg = new WelcomePage(driver);
	}

	@AfterMethod
	public void attachScreenshot(ITestResult result) {
		if (!result.isSuccess()) {
			ChainTestListener.embed(ScreenshotUtility.getScreenshotFile(driver), "image/png");
		}
	}

	@AfterClass(enabled = true)
	public void terminateBrowser() {
		driverActions.teardownBrowser();
	}
}
