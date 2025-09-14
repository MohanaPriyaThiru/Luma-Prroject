package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceelement.AddressPageInterfaceElement;
import com.pageobjectmanager.PageObjectManager;
import com.reuseableMethod.BaseClass;

public class AddressPage extends BaseClass  implements AddressPageInterfaceElement {

	
	@FindBy(xpath = address_xpath )
	private WebElement address ;
	@FindBy(xpath = city_xpath  )
	private WebElement city ;
	@FindBy(xpath = country_xpath )
	private WebElement country ;
	@FindBy(xpath = state_xpath )
	private WebElement state ;
	@FindBy(xpath = zipCode_xpath )
	private WebElement zipCode;
	@FindBy(xpath = phoneNo_xpath )
	private WebElement phoneNo;
	@FindBy(xpath = radio_xpath )
	private WebElement radio;
	@FindBy(xpath = nextButton_xpath )
	private WebElement nextButton;
	
	public AddressPage() {

	PageFactory.initElements(driver, this);
	}
	
public void addressPageElement() throws Throwable {
	//scrollToElement(address,"viewelement");
	Thread.sleep(3000);
	passingInput(address,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("Address"));
//	scrollToElement(city,"viewelement");
	passingInput(city,PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("City"));
	
	dDMethod(country, "text", "India");
	Thread.sleep(3000);
	dDMethod(state, "value", "563");
	passingInput(zipCode, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("ZipCode"));
	passingInput(phoneNo, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("PhoneNo"));
	elementClick(radio);
	elementClick(nextButton);
	takesSnap("C:\\Users\\MOHANA PRIYA.T\\eclipse-workspace\\MavenProject\\Screenshot", "Address", ".png");
}
}
