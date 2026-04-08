package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactInfoPage {
	
	WebDriver driver;
	public ContactInfoPage(WebDriver driver) {                         //Rule 3:Object Initialization
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	   
	
	@FindBy(name="lastname")
	private WebElement lastNameEdit;
	
	@FindBy(name="support_start_date")
	private WebElement startdateEdit;
	
	@FindBy(name="support_end_date")
	private WebElement enddateEdit;
	
	@FindBy(xpath="(//input[@title='Save [Alt+S]'])[1]")
	private WebElement saveBtn;

	
	public WebElement getLastNameEdit() {
		return lastNameEdit;
	}

	public WebElement getStartdateEdit() {
		return startdateEdit;
	}

	public WebElement getEnddateEdit() {
		return enddateEdit;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void createContacts(String lastName) {
	lastNameEdit.sendKeys(lastName);
	//ShipAddressEdit.sendKeys(");
	saveBtn.click();
	}
	
	public void createContacts(String lastName , String startDate, String endDate) {
		lastNameEdit.sendKeys(lastName);
		startdateEdit.sendKeys(startDate);
		enddateEdit.sendKeys(endDate);
		saveBtn.click();
		}
}
