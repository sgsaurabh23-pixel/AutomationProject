package com.qa.demoshop.utilities;

import java.io.FileInputStream;
import java.util.Properties;

import com.qa.demoshop.constants.FrameworkPaths;

public class ReadConfigProperty {
	public Properties prop;

	public ReadConfigProperty() {
		try {
			FileInputStream fis = new FileInputStream(FrameworkPaths.PROPERTYFILEPATH);
			prop = new Properties();
			prop.load(fis);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String getProperty(String key) {
		return prop.getProperty(key);
	}
}
