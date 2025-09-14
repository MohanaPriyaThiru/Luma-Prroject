package com.runnerClass;

import java.io.IOException;

import com.pageobjectmanager.PageObjectManager;
import com.reuseableMethod.BaseClass;

public class LumaRunner extends BaseClass{

	public static void main(String[] args) throws Throwable {
		  browserLaunch(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("Browser"));
		  launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("URL"));
		  PageObjectManager.getPageObjectManager().getLoginPage().validlogin();
		 PageObjectManager.getPageObjectManager().getSearchPage().searchPageElement();
		 PageObjectManager.getPageObjectManager().getAddressPage().addressPageElement();
		 PageObjectManager.getPageObjectManager().getPayementPage().paymentPageElement();
	}
	
}