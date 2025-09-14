package com.interfaceelement;

public interface AddressPageInterfaceElement {

	//String addAddress_xpath = "(//button[@type='button'])[5]";
	String address_xpath = "(//input[@class='input-text'])[6]";
	String city_xpath = "(//input[@class='input-text'])[9]";
	String country_xpath = "(//select[@class='select'])[2]";
	String state_xpath = "(//select[@class='select'])[1]";
	String zipCode_xpath = "(//input[@class='input-text'])[11]";
	String phoneNo_xpath = "(//input[@class='input-text'])[12]";
	String radio_xpath = "//input[@type='radio']";
	String nextButton_xpath = "//span[text()='Next']";
	
	
	
}
