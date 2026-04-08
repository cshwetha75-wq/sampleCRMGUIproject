package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingContactLinkPage {

	WebDriver driver;
	@FindBy(linkText = "Contacts")
	private WebElement createconlink;
	
	
	
	public WebElement getCreateconlink() {
		return createconlink;
	}
	public CreatingContactLinkPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
}

