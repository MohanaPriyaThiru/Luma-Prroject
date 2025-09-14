package com.pageobjectmanager;

import com.pageobjectmodel.AddressPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.PaymentPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {

	private LoginPage loginPage;
	private FileReaderManager fileReader;
	private static PageObjectManager pageObjectManager;
	private SearchPage searchPage;
	private AddressPage addressPage;
	private PaymentPage paymentPage;
	
	public LoginPage getLoginPage() {
		if (loginPage==null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}	
	public FileReaderManager getFileReader() {
		if (fileReader==null) {
			fileReader = new FileReaderManager();
		}
		return fileReader;
	}
	public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager==null) {
			pageObjectManager = new PageObjectManager();	
	}
		return pageObjectManager;
	}
	public SearchPage getSearchPage() {
		if (searchPage == null ) {
			searchPage = new SearchPage();
		}
		return searchPage;
	}
	
	public AddressPage getAddressPage() {
		if(addressPage == null) {
			addressPage = new AddressPage();
		}
		return addressPage;
	}
	public PaymentPage getPayementPage() {
		if(paymentPage == null) {
			paymentPage = new PaymentPage();
		}
		return paymentPage;
	}
}
	