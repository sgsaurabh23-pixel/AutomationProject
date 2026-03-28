package com.qa.demoshop.testdata;

import org.testng.annotations.DataProvider;

import com.qa.demoshop.utilities.FakeDataGenerator;

public class RegisterUserData {

	@DataProvider(name = "regData")
	public String[][] registerData() {
		String[][] regData = new String[1][4];
		regData[0][0] = FakeDataGenerator.getFirstName();
		regData[0][1] = FakeDataGenerator.getLastName();
		regData[0][2] = FakeDataGenerator.getEmail();
		regData[0][3] = FakeDataGenerator.getPassword();
		return regData;
	}
}