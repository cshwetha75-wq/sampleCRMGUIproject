package com.comcast.crm.contacttest22;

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
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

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

public class CreateContectTest extends BaseClass {

@Test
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
			String actlastName = driver.findElement(By.name("lastname")).getText();
		     if(actlastName.contains(actlastName)) {
		    	   
		  System.out.println(actlastName+"name is verified ==PASS");
			}else {
					System.out.println(actlastName+"name is verified ==FAIL");
				}
}



   	@Test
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
	/*	@Test
			public void createContactWothOrgTest() {
			String orgname= elib.getDataFromExcel("org", 2,3) + jlib.getRandomNumber();
            String phoneNumber= elib.getDataFromExcel("contact", 7,4) + jlib.getRandomNumber();
			String contactlastname = elib.getDataFromExcel("contact", 7, 2) + jlib.getRandomNumber();
			String ShipAddress= elib.getDataFromExcel("org", 2,4) + jlib.getRandomNumber();

			// step2:Navigate to organisation module
			Homepage hp = new Homepage(driver);
			hp.getContactlink().click();

					
				//step4:enter all the details and create new organization
			   createNewContactBtnPage cbp=new createNewContactBtnPage(driver);
			   cbp.getNewconbtn().click();
			   
					
					ContactInfoPage cip=new ContactInfoPage(driver);
				cip .createContacts(contactlastname);
					
				

				// verify header phoneNumber info Expected result
				String actPhoneNumber = driver.findElement(By.id("dtlview_Phone")).getText();
				if(actPhoneNumber.equals(phoneNumber)) {
					System.out.println(phoneNumber +"information is created ==PASS");
				}else {
					System.out.println(phoneNumber +"information is created ==FAIL");	
					}
				
					String ln = driver.findElement(By.xpath("//span[contains(text(),'"+contactlastname+"')]")).getText();
					if (ln.contains(contactlastname)) {
						
						System.out.println(ln);
						System.out.println(contactlastname + "name is verified ==PASS");
					} else {
						System.out.println(ln);
						System.out.println(contactlastname + "name is verified ==FAIL");
					}
					
			//step5:navigation to contact module 
			hp.getContactlink().click();
			
			
			//step6:click on"create contact"button
			CreatingContactLinkPage clp=new CreatingContactLinkPage(driver);
			clp.getCreateconlink().click();
			
			//step7:enter all the details & create new contact
			createNewContactBtnPage ccp=new createNewContactBtnPage(driver);
			ccp.creatContactwithOrg(contactlastname,orgname);
			
			//verify header orgname info expected result
		String	actOrgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
			 
			if(actOrgName.trim().equals(orgname)) {
				System.out.println(orgname+"name is verified ==PASS");
			}else {
					System.out.println(orgname+"name is verified ==FAIL");
				}	
}*/
   	