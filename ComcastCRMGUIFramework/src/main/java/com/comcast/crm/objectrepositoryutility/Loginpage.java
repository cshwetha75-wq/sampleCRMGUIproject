package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
/**
 * @author Shwetha
 * 
 * Contains Login Page elements & business library like login()
 */
public class Loginpage  extends WebDriverUtility {                                       //Rule 1:create a separate java class
                        
	WebDriver driver;
	public Loginpage(WebDriver driver) {                         //Rule 3:Object Initialization
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="user_name")                                     //Rule 2 : Object Creation
private	WebElement usernameEdit ;
	
	@FindBy(name="user_password")
	private	WebElement passwordEdit ;
	
	@FindBy(id="submitButton")
	private	WebElement loginbtn ;
	      //Rule 3:Object Initialization
	
         //Rule 4:ObjectEncapsulation

	public WebElement getUsernameEdit() {
		return usernameEdit;
	}

	public WebElement getPasswordEdit() {
		return passwordEdit;
	}

	public WebElement getLoginbutton() {
		return loginbtn;
	}
	/**
	 * login to application based on username ,password,url arguments
	 * @param URL
	 * @param username
	 * @param password
	 */
	//Rule 5:provide Action
	public void logicToapp(String URL, String USERNAME,String PASSWORD) {
		waitForPageToLoad(driver);
		driver.get(URL);
		driver.manage().window().maximize();
		usernameEdit.sendKeys(USERNAME);
		passwordEdit.sendKeys(PASSWORD);
		loginbtn.click();
	}
}
