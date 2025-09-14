package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceelement.PaymentPageInterfaceElement;
import com.reuseableMethod.BaseClass;

public class PaymentPage extends BaseClass implements PaymentPageInterfaceElement {
	
@FindBy(name = cBox_name)
private WebElement checkBox;
@FindBy(xpath= placeOrder_xpath)
private WebElement placeOrder;
@FindBy (xpath = orderNo_xpath)
private WebElement orderNo;

public PaymentPage() {
	PageFactory.initElements(driver, this);
	
}


public void paymentPageElement() throws Throwable {
	
	implicitWait1(30);
	elementClick(checkBox);
	
	elementClick(placeOrder);
	Thread.sleep(3000);
	takesSnap("C:\\Users\\MOHANA PRIYA.T\\eclipse-workspace\\MavenProject\\Screenshot", "purchase", ".png");
	
	getText(orderNo);
	
	
	
	
	
	
}
}
