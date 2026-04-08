package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Organizationspage {
	
	WebDriver driver;
	public Organizationspage(WebDriver driver) {                         //Rule 3:Object Initialization
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	 @FindBy (name="search_text")
	 private WebElement searchEdit;
	 
	 @FindBy (name="search_field")
	 private WebElement searchDD;
	 
	 
	
	@FindBy(xpath="//img[@alt='Create Organization...']")
	private WebElement createNewOrgBtn;

	@FindBy (name="submit")
	 private WebElement searchBtn;
	 
	public WebElement getSearchEdit() {
		return searchEdit;
	}


	public WebElement getSearchDD() {
		return searchDD;
	}


	public WebElement getCreateNewOrgBtn() {
		return createNewOrgBtn;
	}


	public WebElement getSearchBtn() {
		return searchBtn;
	}
	
	
	

}
