package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileReaderManager {

	private static FileInputStream fileInputStream;
	private static Properties property;
	
	private static void setProperty() throws IOException {
		File file = new File("C:\\Users\\MOHANA PRIYA.T\\eclipse-workspace\\MavenProject\\src\\test\\resources\\TestData.properties");
		fileInputStream = new FileInputStream(file);
		property = new Properties();
		property.load(fileInputStream);
		
	
	}
	
	public static String getDataProperty(String value) throws IOException {
		setProperty();
		String data = property.getProperty(value);
		return data;
		
	}
}