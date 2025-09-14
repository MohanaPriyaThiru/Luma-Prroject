package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceelement.LoginPageInterfaceElement;
import com.pageobjectmanager.PageObjectManager;
import com.reuseableMethod.BaseClass;
import com.utility.FileReaderManager;

public class LoginPage extends BaseClass implements LoginPageInterfaceElement{
	
	@FindBy(xpath = signIn_xpath)
	private WebElement signIn;
	@FindBy(id = userName_id)
	private WebElement userName;
	@FindBy(id = password_id)
	private WebElement password;
	@FindBy(xpath = click_xpath)
	private WebElement click;
	
	 public LoginPage() {
	PageFactory.initElements(driver, this);
	 
	 }

	 public void validlogin() throws Throwable {
		 elementClick(signIn);
		passingInput(userName,FileReaderManager.getDataProperty("email"));
		passingInput(password,FileReaderManager.getDataProperty("pass"));
		 elementClick(click);
		 Thread.sleep(3000);
		 takesSnap("C:\\Users\\MOHANA PRIYA.T\\eclipse-workspace\\MavenProject\\Screenshot", "loginPage", ".png");
	 }
}