package com.comcast.crm.contacttest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.objectrepositoryutility.ContactInfoPage;
import com.comcast.crm.objectrepositoryutility.CreatingContactLinkPage;
import com.comcast.crm.objectrepositoryutility.CreatingnewOrganizationpage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfopage;
import com.comcast.crm.objectrepositoryutility.Organizationspage;
import com.comcast.crm.objectrepositoryutility.createNewContactBtnPage;
/**
 * @author Shwetha
 */
public class CreateContectTest extends BaseClass {

@Test(groups="smokeTest")
public void createContactTest() throws Throwable, Throwable  {
		// read testScript data from excel file
		String lastname = elib.getDataFromExcel("contact", 7,2) + jlib.getRandomNumber();
		//String ShipAddress = elib.getDataFromExcel("contact", 7, 4);

		// step2:Navigate to organisation module
		Homepage hp = new Homepage(driver);
		hp.getContactlink().click();

		//step3:click on creat organization button
		
			//step4:enter all the details and create new organization
		   createNewContactBtnPage cbp=new createNewContactBtnPage(driver);
		   cbp.getNewconbtn().click();
			
			//verify Header msg Expected result
		   ContactInfoPage cip = new ContactInfoPage(driver);
		   cip.createContacts(lastname);
		   
		     //String actlastName = cip.getLastNameEdit().getText()
		   
		     String actHearder = cbp.getHeaderMsg().getText();
		     boolean status = actHearder.contains(lastname);
		     Assert .assertEquals(status, true);

			String actlastName = cbp.getSavenameMsg().getText();
		     SoftAssert soft = new SoftAssert();
		     soft.assertEquals(actlastName, lastname);
		    
}



   	@Test(groups="regressionTest")
			public void createContactWithsupportDateTest() throws IOException, Exception {
				//read testScript data from excel file
				String contactlastname = elib.getDataFromExcel("contact", 7, 2) + jlib.getRandomNumber();
				
				// step2:Navigate to organisation module
				Homepage hp = new Homepage(driver);
				hp.getContactlink().click();

						
					//step4:enter all the details and create new organization
				   createNewContactBtnPage cbp=new createNewContactBtnPage(driver);
				   cbp.getNewconbtn().click();
				   
						// step5:enter all the details and create new organisation
				   
						String startDate=jlib.getSystenDateYYYYDDMM();
						String endDate=jlib.getRequiredDateYYYYDDMM(30);
						
						System.out.println(startDate);
						System.out.println(endDate);
						
						
						ContactInfoPage cip = new ContactInfoPage(driver);
						cip.getStartdateEdit().clear();
						cip.getEnddateEdit().clear();
						cip.createContacts(contactlastname,startDate,endDate);
						
						// verify Header msg Expected result
						
						String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
						if (actStartDate.contains(startDate)) {
							System.out.println(actStartDate + "date is verified ==PASS");
						} else {
							System.out.println(actStartDate + "date is not verified ==FAIL");
						}
						
						String actEndDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
						if (actEndDate.contains(endDate)) {
							System.out.println(actEndDate + "date is verified ==PASS");
						} else {
							System.out.println(actEndDate + "date is not verified ==FAIL");
						}
			}
			
}	
	   	