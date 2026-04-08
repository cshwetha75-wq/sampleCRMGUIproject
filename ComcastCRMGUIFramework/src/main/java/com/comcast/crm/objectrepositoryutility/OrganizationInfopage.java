package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfopage {
	
	WebDriver driver;
	public OrganizationInfopage(WebDriver driver) {                         //Rule 3:Object Initialization
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	
		
	@FindBy(className  ="dvHeaderText")
private WebElement headerMsg;
	
	public WebElement getHeaderMsg() {
		return headerMsg;
	}	

	
}
