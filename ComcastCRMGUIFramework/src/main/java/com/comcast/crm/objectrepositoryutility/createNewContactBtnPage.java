package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class createNewContactBtnPage {
	WebDriver driver;
	public createNewContactBtnPage(WebDriver driver) {
		 this.driver= driver;
		 PageFactory.initElements(driver, this);
		 } 
	
	@FindBy(className = "dvHeaderText")
	private WebElement headerMsg;
	
	@FindBy(id = "dtlview_Last Name")
	private WebElement savenameMsg;
	
	
	 @FindBy(xpath="//img[@title='Create Contact...']")
	private WebElement newconbtn;
	 
	 public WebElement getNewconbtn() {
		 return newconbtn;
	 }

	 public WebElement getHeaderMsg() {
		 return headerMsg;
	 }

	 public WebElement getSavenameMsg() {
		 return savenameMsg;
	 }

	
	 
}
