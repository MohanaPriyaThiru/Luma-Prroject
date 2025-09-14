package com.runnerClass;

import java.io.IOException;

import org.openqa.selenium.By;

import com.pageobjectmanager.PageObjectManager;
import com.reuseableMethod.BaseClass;
import com.utility.ExcelReadData;

public class ReadExcelFileRunner extends BaseClass{
	public static void main(String[] args) throws Throwable {
		browserLaunch(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("Browser"));
	    launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("NewURL"));
	    String userName = ExcelReadData.readParticularData(1, 0);
	    driver.findElement(By.xpath("//input[@aria-required='true']")).sendKeys(userName);
	    String pass = ExcelReadData.readParticularData(1,1);
	    driver.findElement(By.xpath("//input[@type='password']")).sendKeys(pass);
	    takesSnap("C:\\Users\\MOHANA PRIYA.T\\eclipse-workspace\\MavenProject\\Screenshot","lnsta",".png");
	 
	}

}
