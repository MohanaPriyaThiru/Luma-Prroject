package com.runnerClass;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.reuseableMethod.BaseClass;

public class TestRunner extends BaseClass {
	
	public static void main(String[] args) throws InterruptedException, IOException {
		browserLaunch("Chrome");
		launchUrl("https://www.facebook.com/");
		getURL_Title("currentURL");
		WebElement userName = driver.findElement(By.id("email"));
	    passingInput(userName,"priyarox1190@gmail.com");
	    WebElement login= driver.findElement(By.name("login"));
	    //Thread.sleep(2000);
	    elementClick(login);
	    takesSnap("C:\\Users\\MOHANA PRIYA.T\\eclipse-workspace\\MavenProject\\Screenshot\\","Facebook",".png");
	    navigationToMethods("https://www.flipkart.com/");
	    WebElement cart = driver.findElement(By.xpath("(//a[@title='Cart'])[2]"));
	    getText(cart);
		navigationMethods("refresh");
		navigationToMethods("https://letcode.in/alert");
		WebElement prompt = driver.findElement(By.id("prompt"));
		prompt.click();
		
		promptAlert("MOHANAPRIYA");
		takesSnap("C:\\Users\\MOHANA PRIYA.T\\eclipse-workspace\\MavenProject\\Screenshot\\","prompt",".png");
		//navigationToMethods("https://letcode.in/test");
		
	/*	WebElement radio = driver.findElement(By.linkText("Toggle"));
		scrollToElement(radio,"view");
		clickActionMethod(radio,"click");
		WebElement radiobutton = driver.findElement(By.id("yes"));
		clickActionMethod(radiobutton,"click");
		//navigateToMathods();*/
		navigateToMethods();
		
	
		endingSessions("close");
		
	}

	private static void navigateToMethods() {
		// TODO Auto-generated method stub
		
	}

}