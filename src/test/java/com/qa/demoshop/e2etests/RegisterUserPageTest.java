package com.qa.demoshop.e2etests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.demoshop.base.BaseTest;
import com.qa.demoshop.constants.FrameworkConstants;
import com.qa.demoshop.pageobjects.RegisterUserPage;
import com.qa.demoshop.testdata.RegisterUserData;
@Listeners(ChainTestListener.class)
public class RegisterUserPageTest extends BaseTest {

	@BeforeMethod
	public void precondition() {
		registerUserPg = (RegisterUserPage) welcomePg.selectLink("register");
	}
	
	@Test(dataProvider = "regData",dataProviderClass = RegisterUserData.class,invocationCount = 5)
	public void registerUserTest(String fn, String ln, String email, String psw) {
		String expectedRegPageUrl = FrameworkConstants.REGISTER_PAGE_URL;
		String actualRegPageUrl = registerUserPg.validateRegisterPageURL();
		Assert.assertEquals(actualRegPageUrl, expectedRegPageUrl);
		Reporter.log("Register page url is validated ", true);
		ChainTestListener.log("Register page url is validated ");

		String actualConfirmMsg = registerUserPg.registerUser("male",fn,ln,email,psw);
		String expectedconfirmMsg = FrameworkConstants.USER_REGISTERED_CONFIRMATION_MSG;
		Assert.assertEquals(actualConfirmMsg, expectedconfirmMsg);
		Reporter.log("User registration successful", true);
		ChainTestListener.log("User registration successful");

		registerUserPg.logout();
	}
}
