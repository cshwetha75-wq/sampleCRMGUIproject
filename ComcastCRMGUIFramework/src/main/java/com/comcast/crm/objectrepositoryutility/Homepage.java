package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {                          //Rule 1:create a separate java class
    
WebDriver driver;
public Homepage(WebDriver driver) {                         //Rule 3:Object Initialization
this.driver=driver;
PageFactory.initElements(driver, this);
}
    
	@FindBy(linkText = "Organizations")          //Rule 2 : Object Creation
	private WebElement orglink;
	
	@FindBy(linkText = "Contacts")
	private WebElement contactlink;
	
	@FindBy(linkText = "Compaigns")
	private WebElement compaignlink;
	
	@FindBy(linkText = "More")
	private WebElement morelink;
	
	@FindBy(xpath = "//img[@src='themes/softed/images/user.PNG'] ")
	private WebElement adminImg;	
		
	@FindBy(linkText = "Sign Out")
	private WebElement signOutlink;
	
	public WebElement getOgelink() {                  //Rule 4:ObjectEncapsulation
		return orglink;
	}

	public WebElement getContactlink() {
		return contactlink;
	}
		
public WebElement getCompaignlink() {
		return compaignlink;
	}

	public WebElement getAdminImg() {
	return adminImg;
}

public WebElement getSignOutlink() {
	return signOutlink;
}

	public WebElement getMorelink() {
		return morelink;
	}

public void navigateToCampaignpage() {
Actions	act =new Actions(driver);
	 act.moveToElement(morelink).perform();
compaignlink.click();
}

public void logout() {
	Actions act =new Actions(driver);
	act.moveToElement(adminImg).perform();
	signOutlink.click();
}


}                    	
	
	
	
	
