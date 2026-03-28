package com.qa.demoshop.utilities;

import com.github.javafaker.Faker;

public class FakeDataGenerator {

	static Faker fakeData = new Faker();

	public static String getFirstName() {
		return fakeData.name().firstName();
	}

	public static String getLastName() {
		return fakeData.name().lastName();
	}

	public static String getEmail() {
		return fakeData.internet().emailAddress();
	}

	public static String getPassword() {
		return fakeData.internet().password(8, 16, true, true, true);
	}
}
