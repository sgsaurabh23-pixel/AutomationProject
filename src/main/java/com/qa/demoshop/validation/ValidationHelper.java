package com.qa.demoshop.validation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.qa.demoshop.exceptions.ElementExceptions;

public class ValidationHelper {
	public static void validateLocator(By locator, String methodName) {
		if (locator == null) {
			throw new ElementExceptions("===[validateLocator] The specificied locator is null :\t" + locator + "===");
		}
		if (methodName == null) {
			throw new ElementExceptions(
					"===[validateLocator] The specificied methodname is null :\t" + methodName + "===");
		}
	}

	public static void validateWebElement(WebElement element, String methodName) {
		if (element == null) {
			throw new ElementExceptions(
					"===[validateWebElement] The specificied element is null :\t" + element + "===");
		}
		if (methodName == null) {
			throw new ElementExceptions(
					"===[validateWebElement] The specificied methodname is null :\t" + methodName + "===");
		}
	}

	public static void validateString(String value, String methodName) {
		if (value == null) {
			throw new ElementExceptions("===[validateString] The specificied value is null :\t" + value + "===");
		}
		if (methodName == null) {
			throw new ElementExceptions(
					"===[validateString] The specificied methodname is null :\t" + methodName + "===");
		}
	}
}
