package com.qa.demoshop.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

import com.qa.demoshop.exceptions.FrameworkExceptions;

public class WelcomePage extends BasePage {

	final private By registerLink = By.xpath("//a[@href='/register']");
	final private By loginLink = By.xpath("//a[@href='/login']");
	final private By cartLink = By.xpath("//a[@href='/cart']");
	final private By wishlistLink = By.xpath("//a[@href='/wishlist']");

	private By selectLinkMenu(String linkName) {
		return By.xpath("//a[@href='/" + linkName + "']");
	}

	public WelcomePage(WebDriver driver) {
		super(driver);
	}

	public BasePage selectLink(String linkName) {
		elementActions.clickOnElement(selectLinkMenu(linkName));
		switch (linkName) {
		case "register":
			return new RegisterUserPage(driver);
		default:
			Reporter.log("Invalid link name passed ", true);
			throw new FrameworkExceptions("===You have passed invalid link name===");
		}
	}

	public Boolean visibilityOfRegisterLink() {
		return elementActions.elementDisplayedOnUi(registerLink);
	}

	public Boolean visibilityOfloginLink() {
		return elementActions.elementDisplayedOnUi(loginLink);
	}

	public Boolean visibilityOfcartLink() {
		return elementActions.elementDisplayedOnUi(cartLink);
	}

	public Boolean visibilityOfwishlistLink() {
		return elementActions.elementDisplayedOnUi(wishlistLink);
	}
}
