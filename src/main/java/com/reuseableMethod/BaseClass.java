package com.reuseableMethod;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BaseClass {
	public static WebDriver driver;
	//Launch Browser
	protected static void browserLaunch(String browser) {
		try {
			if (browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
			}else if (browser.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();	
			}else if (browser.equalsIgnoreCase("firefox")) {
				driver  = new FirefoxDriver();
			}else if (browser.equalsIgnoreCase("safari")) {
					driver = new SafariDriver();
			}
			driver.manage().window().maximize();
		} catch (Exception e) {
			
		Assert.fail("Error:Cant Launch The Browser");
	
	}
	}
	
	//Launch URL
	protected static void launchUrl(String url) {
		try {
			driver.get(url);
		} catch (Exception e) {
			Assert.fail("Error:Cant Launch The URL");
	}
	}
	
	//Close and Quit
	protected static void endingSessions(String type) {
		
		try {
			if (type.equalsIgnoreCase("close")) {
			driver.close();
			}else if (type.equalsIgnoreCase("quit")) {
			driver.quit();
			} 
		 }catch (Exception e) {
			Assert.fail("Error:Cant End the session");
		
	}
	}
	
	//GET functions
	protected static void getURL_Title(String type) {
		try {
			if (type.equalsIgnoreCase("currentURL")) {
			driver.getCurrentUrl();
			}else if (type.equalsIgnoreCase("title")) {
				driver.getTitle();
			}
		} catch (Exception e) {
			Assert.fail("Error:Cant get the URL/Title");
		}
		
	}
		
	protected static void getText(WebElement element) {
		try {
			String text = element.getText();
			System.out.println(text);
		} catch (Exception e) {
			Assert.fail("Error:Cant get the Text");
		}
	}
	
		protected static void getAttri(WebElement element,String attri) {
		try {
			String attribute = element.getAttribute(attri);
			System.out.println(attribute);
		} catch (Exception e) {
			Assert.fail("Cant get the Attribute");
		}
	}
	//Navigate methods
	protected static void navigationMethods(String type) {
		try {
			if (type.equalsIgnoreCase("back")) {
			driver.navigate().back();
			}else if (type.equalsIgnoreCase("forward")) {
			driver.navigate().forward();
			}else if (type.equalsIgnoreCase("refresh")) {
			driver.navigate().refresh();
			}
		} catch (Exception e) {
			Assert.fail("Cant Navigate");
		}
	}
		
	protected static void navigationToMethods(String URL) {
				
		try {
			driver.navigate().to(URL);
		} catch (Exception e) {
			Assert.fail("Cant navigate to the New URL");
		}
	}
		
	//Alert
		protected static void alert() {
			
			try {
				driver.switchTo().alert();
			} catch (Exception e) {
			Assert.fail("Cant Switch to Alert");
			
			}
		}
		
		protected static void alert(WebElement element,String type) {
			Alert alert = driver.switchTo().alert();
			try {
				if(type.equalsIgnoreCase("Accept")) {
			alert.accept();
				}else if(type.equalsIgnoreCase("cancel")) {
					alert.dismiss();
				}else if(type.equalsIgnoreCase("Text")) {
					alert.getText();
				}
			} catch (Exception e) {
		Assert.fail("Error:Cant click the button");
			}
			
		}
		
		protected static void promptAlert(String Values) {
			try {
				Alert alert = driver.switchTo().alert();
				alert.sendKeys(Values);
				alert.accept();
			} catch (Exception e) {
				Assert.fail("Error:cant Switch to prompt alert");
			}
		}
		
		//Frames
		protected static void framesMethod(WebElement element, String type, String value) {
			
			
			try {
				if (type.equalsIgnoreCase("ByIndex")) {
				driver.switchTo().frame(Integer.parseInt(value));
				}else if (type.equalsIgnoreCase("ByIdorName")) {
				driver.switchTo().frame(value);
				}else if (type.equalsIgnoreCase("ByWebelement name")) {
				driver.switchTo().frame(element);
				}
			} catch (NumberFormatException e) {
			Assert.fail("Error:Cant Switch to Frame");	
			}
			
		}
			
		protected static void parentFrame(String type) {
				try {
					if (type.equalsIgnoreCase("parent")) {
					driver.switchTo().parentFrame();
					}else if (type.equalsIgnoreCase("default")) {
					driver.switchTo().defaultContent();
					}
				} catch (Exception e) {
					Assert.fail("Error:Cant Switch to Frame");
				}
					
		}
		//SendKeys
		protected static void passingInput(WebElement element, String input) {
			try {
				element.sendKeys(input);
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		//Click Method
		protected static void elementClick(WebElement element) {
			
			try {
				element.click();
			} catch (Exception e) {
				Assert.fail("Error:cant click");
			}
		}
		//TakeScreenshot 
		protected static void takesSnap(String location,String name,String formt) throws IOException {
			try {
				TakesScreenshot ts = (TakesScreenshot)driver;
				File source = ts.getScreenshotAs(OutputType.FILE);
				File des = new File(location+name+formt);
				FileHandler.copy(source, des);
			} catch (WebDriverException e) {

				Assert.fail("Error:Cant take snaps");
			}
			
		}
		//Actions
		protected static void clickActionMethod(WebElement element, String type) {
		
			try {
				Actions action = new Actions (driver);
				if (type.equalsIgnoreCase("click")) {
				action.click(element).build().perform();
				}else if(type.equalsIgnoreCase("doubleClick")) {
					action.doubleClick(element).build().perform();
				} else if (type.equalsIgnoreCase("rightClick")) {
					action.contextClick(element).build().perform();
				} else if (type.equalsIgnoreCase("hold")) {
					action.clickAndHold(element).build().perform();
				}else if (type.equalsIgnoreCase("release")) {
					action.release(element).build().perform();
				}
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
}
		
		//JavaScript Executor
		protected static void scrollToElement(WebElement element, String type) {
		
			try {
				if (type.equalsIgnoreCase("viewelement")) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].scrollIntoView(true);", element);
				}else if (type.equalsIgnoreCase("click")) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
	            js.executeScript("arguments[0].click();", element);
				}

			} catch (Exception e) {
				Assert.fail("Error:Cant Scroll to the element");
			}
		}
//IsDisplayed/IsSelected/IsEnabled		
		
		protected static void methods(WebElement element, String type) {
			try {
				if (type.equalsIgnoreCase("displayed")) {
				boolean displayed = element.isDisplayed();
				if (displayed == true) {
					System.out.println("the element is displayed");
				}else {
					System.out.println("the element is not displayed");

				}
				}else if (type.equalsIgnoreCase("enabled")) {
					boolean enabled = element.isEnabled();
					if (enabled == true) {
						System.out.println("the element is enabled");
					}else {
						System.out.println("the element is disabled");

					}
					
				}else if (type.equalsIgnoreCase("selected")) {
				boolean selected = element.isSelected();
				if ( selected== true) {
					System.out.println("the element is selected");
				}else {
					System.out.println("the element is not not selected");

				}
}
			} catch (Exception e) {
				Assert.fail("error: Element not found");
			}
		
		}
		
		//Window Handles
		protected static void windowHandle() {
			try {
				String id = driver.getWindowHandle();
				driver.switchTo().window(id);
			} catch (Exception e) {
				Assert.fail("Error:Cant get the Current Id");
			
			
		}
		
		}
		//DropDown Methods
		
		protected static void dDMethod(WebElement element,String type, String value) {
			
			try {
				Select sel = new Select(element);
				if(type.equalsIgnoreCase("value")) {
				sel.selectByValue(value);
				}else if(type.equalsIgnoreCase("index")){
					sel.selectByIndex(Integer.parseInt(value));
				}else if (type.equalsIgnoreCase("text")) {
					sel.selectByVisibleText(value);
				}
			} catch (Exception e) {
			
				Assert.fail("ERROR:Cant Select dropdown");
			}
			
		}
		
		//CheckBox Method
		protected static void checkBoxMethod(WebElement element) {
			try {
				if (!element.isSelected()) {
				    element.click();
				}
			} catch (Exception e) {
				Assert.fail("ERROR:Cant Check CheckBox");
			}

		}
		
		//Wait Concepts
		
		//IMPLICITLY WAIT
		protected static void implicitWait1(int sec) {
			try {
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(sec));
			} catch (Exception e) {
			Assert.fail("Error occured during implicitwait");
			}
		}
		
		//EXPLICITLY WAIT
		protected static void expicitlyWait(WebElement element , int sec, String type) {
			try {
				// for element to be Click
				WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(sec));
				
				if (type.equalsIgnoreCase("Click")) {
				//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
				wait.until(ExpectedConditions.elementToBeClickable(element));
				}
				
				// For Element to be visible
				if (type.equalsIgnoreCase("Visible")) {
				//	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(sec));
				         wait.until(ExpectedConditions.visibilityOf(element));
				             	
				 }
			} catch (Exception e) {
				Assert.fail("Error occured during Explicitwait");
			}
           /* if (type.equalsIgnoreCase("WaitforPresent")){
           // WebElement waitForPresence(By locator) {
                 wait.until(ExpectedConditions.presenceOfElementLocated());*/

		}
		
		
		
		
		
		
		
		
		
		
		

		
		
			
	
}
