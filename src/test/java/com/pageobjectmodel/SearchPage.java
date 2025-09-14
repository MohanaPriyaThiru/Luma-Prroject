package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.interfaceelement.SearchPageInterfaceElement;
import com.reuseableMethod.BaseClass;

public class SearchPage extends BaseClass implements SearchPageInterfaceElement   {

	@FindBy(xpath= men_xpath)
	private WebElement men;
	@FindBy(xpath = Jacket_xpath)
	private WebElement jacket;
	@FindBy(xpath = Montona_xpath )
	private WebElement montona;
	@FindBy(xpath = size_xpath )
	private WebElement size;
	@FindBy(xpath = colour_xpath )
	private WebElement colour;
	@FindBy(xpath = addToCart_xpath )
	private WebElement addToCart;
	@FindBy(xpath = cart_xpath )
	private WebElement cart;
	@FindBy(xpath = checkout_xpath )
	private WebElement checkout;
	
	
	
	public SearchPage() {
PageFactory.initElements(driver,this);
	
	}
	
	public  void searchPageElement() throws Throwable {
		elementClick(men);
		Thread.sleep(3000);
		elementClick(jacket);
		
		elementClick(montona);
		elementClick(size);
		elementClick(colour);
		scrollToElement(addToCart, "viewElement");
		Thread.sleep(3000);
		elementClick(addToCart);
		takesSnap("C:\\Users\\MOHANA PRIYA.T\\eclipse-workspace\\MavenProject\\Screenshot", "addtocart",".png");
		
		scrollToElement(cart, "viewElement");
		Thread.sleep(2000);
		elementClick(cart);
		elementClick(checkout);
	}
	
	
	
}
