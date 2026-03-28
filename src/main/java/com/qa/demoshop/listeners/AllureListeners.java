package com.qa.demoshop.listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.qa.demoshop.factory.DriverManager;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;

public class AllureListeners implements ITestListener {

	public String getMethodName(ITestResult result) {
		return result.getMethod().getConstructorOrMethod().getName();
	}

	@Attachment(value = "{0}", type = "text/plain")
	public String getTextLog(String log) {
		return log;
	}

	@Attachment(value = "{0}", type = "text/html")
	public String getHtmlLog(String log) {
		return log;
	}

	@Attachment(value = "Capture the screenshot", type = "image/png")
	public byte[] getScreenshotBytes(WebDriver driver) {
		TakesScreenshot ts = (TakesScreenshot) driver;
		byte[] src = ts.getScreenshotAs(OutputType.BYTES);
		return src;
	}

	// It will execute one before and after suite in xmlfile
	public void onStart(ITestContext context) {
		Reporter.log("I am exectuing the suite named as :" + context.getName(), true);
		Allure.step("I am exectuing the suite named as :" + context.getName());
	}

	public void onFinish(ITestContext context) {
		Reporter.log("I have finished exectuion of suite named as :" + context.getName(), true);
		Allure.step("I have finished exectuion of suite named as :" + context.getName());

	}

	// It will get executed based on test execution status from each test of xml file
	public void onTestStart(ITestResult result) {
		Reporter.log("I am exectuing the Test named as :" + result.getName(), true);
		Allure.step("I am exectuing the Test named as :" + result.getName());
	}

	public void onTestSuccess(ITestResult result) {
		Reporter.log("The test execution is SUCCESS which is named as :" + result.getName(), true);
		Allure.step("The test execution is SUCCESS which is named as :" + result.getName());
	}

	public void onTestFailure(ITestResult result) {
		Reporter.log("The test execution is FAILURE which is named as :" + result.getName(), true);
		Allure.step("The test execution is FAILURE which is named as :" + result.getName());
		if(DriverManager.getDriver() instanceof WebDriver) {
			getScreenshotBytes(DriverManager.getDriver());
			Reporter.log("The screenshot is captured for failure method\t:" + getMethodName(result), true);
			Allure.step("The screenshot is captured for failure method\t:" + getMethodName(result));
		}
		getHtmlLog(getMethodName(result)+"\t The screenshot is captured for failure method");
	}

	public void onTestSkipped(ITestResult result) {
		Reporter.log("The test execution is SKIPPED which is named as :" + result.getName(), true);
		Allure.step("The test execution is SKIPPED which is named as :" + result.getName());
	}
}
