package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreatingnewOrganizationpage {
	
	WebDriver driver;
	public CreatingnewOrganizationpage(WebDriver driver) {                         //Rule 3:Object Initialization
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	   
	
	@FindBy(name="accountname")
	private WebElement orgNameEdit;
	
	@FindBy(name="industry")
	private WebElement industryDB;
	
	@FindBy(xpath ="(//select[@class='small'])[4]")
	private WebElement typeDB;
	
	@FindBy(name="phone")
	private WebElement phoneNumberEdit;
	
	@FindBy(name="ship_street")
	private WebElement ShipAddressEdit;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;

	public WebElement getOrgNameEdit() {
		return orgNameEdit;
	}

public WebElement getShipAddressEdit() {
		return ShipAddressEdit;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}
	
	public WebElement getTypeDB() {
		return typeDB;
	}

	public WebElement getPhoneNumberEdit() {
		return phoneNumberEdit;
	}

	
	public void createOrg(String orgName , String ShipAddress) {
		orgNameEdit.sendKeys(orgName);
		ShipAddressEdit.sendKeys(ShipAddress);
		saveBtn.click();
	}
		
	public void createOrg(String orgName , String ShipAddress, String phoneNumber) {
		orgNameEdit.sendKeys(orgName);
		ShipAddressEdit.sendKeys(ShipAddress);
		phoneNumberEdit.sendKeys(phoneNumber);
		saveBtn.click();
		} 
	
	public void createOrg(String orgName , String ShipAddress, String industry,String type) {
		orgNameEdit.sendKeys(orgName);
		ShipAddressEdit.sendKeys(ShipAddress);
		Select sel = new Select(industryDB);
		sel.selectByVisibleText(industry);
		Select sel1 = new Select(typeDB);
		sel1.selectByVisibleText(type);
		saveBtn.click();
		}
	
	
	
	
	
	
	
}
