package com.qa.demoshop.smoketests;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.demoshop.base.BaseTest;

@Listeners(ChainTestListener.class)
public class WelcomePageSmokeTest extends BaseTest {
	@Test
	public void checkRegisterLink() {
		Boolean visibilityOfRegisterLink = welcomePg.visibilityOfRegisterLink();
		Assert.assertTrue(visibilityOfRegisterLink);
		Reporter.log("checkRegisterLink Test is validated", true);
		ChainTestListener.log("checkRegisterLink Test is validated");
//		Assert.fail();
	}

	@Test
	public void checkLoginLink() {
		Boolean visibilityOfloginLink = welcomePg.visibilityOfloginLink();
		Assert.assertTrue(visibilityOfloginLink);
		Reporter.log("checkLoginLink Test is validated", true);
		ChainTestListener.log("checkLoginLink Test is validated");
//		Assert.fail();

	}

	@Test
	public void checkCartLink() {
		Boolean visibilityOfcartLink = welcomePg.visibilityOfcartLink();
		Assert.assertTrue(visibilityOfcartLink);
		Reporter.log("checkCartLink Test is validated", true);
		ChainTestListener.log("checkCartLink Test is validated");
//		Assert.fail();

	}

	@Test
	public void checkWishlistLink() {
		Boolean visibilityOfwishlistLink = welcomePg.visibilityOfwishlistLink();
		Assert.assertTrue(visibilityOfwishlistLink);
		Reporter.log("checkWishlistLink Test is validated", true);
		ChainTestListener.log("checkWishlistLink Test is validated");
//		Assert.fail();

	}
}
