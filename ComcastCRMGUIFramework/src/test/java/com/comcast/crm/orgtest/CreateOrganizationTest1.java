package com.comcast.crm.orgtest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.generic.databasesecurity.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.listernerutility.Listimpclass;
import com.comcast.crm.objectrepositoryutility.CreatingnewOrganizationpage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.Loginpage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfopage;
import com.comcast.crm.objectrepositoryutility.Organizationspage;

public class CreateOrganizationTest1 extends BaseClass {


	@Test(groups="smokeTest")
	public void CreateOrgTest() throws Throwable, Exception {
		UtilityClassObject.getTest().log(Status.INFO, "read data from excel");
		//read testScript data from excel file
		String orgname =elib.getDataFromExcel("org",1, 2)+jlib.getRandomNumber();
		String ShipAddress =elib.getDataFromExcel("org",1, 3);	
		
		UtilityClassObject.getTest().log(Status.INFO, "navigate to org page");
	   Homepage hp=new Homepage(driver);
	   hp.getOgelink().click();
		 	   
		//step3:click on creat organization button
	   UtilityClassObject.getTest().log(Status.INFO, "navigate to create org pge");

	   Organizationspage cnp=new Organizationspage(driver);
	   cnp.getCreateNewOrgBtn().click();
		
		//step4:enter all the details and create new organization
	   UtilityClassObject.getTest().log(Status.INFO, "create a new org");

	   CreatingnewOrganizationpage cnop=new CreatingnewOrganizationpage(driver);
	   //cnop.createOrg(orgname);
	   cnop.createOrg(orgname, ShipAddress);
	   UtilityClassObject.getTest().log(Status.INFO, orgname+"====>create a new org");

		//verify Header msg Expected result
	   OrganizationInfopage oip = new OrganizationInfopage(driver);
	     String actOrgName =oip.getHeaderMsg().getText();
		if (actOrgName.contains(orgname)) {
			System.out.println(orgname+"name is verified ==PASS");
		}else {
				System.out.println(orgname+"name is verified ==FAIL");
			}
			
	}
		@Test(groups="regressionTest")
	public void  createOrgWithPhoneNumberTest() throws Throwable, Exception {
		
		//read testScript data from excel file
		String orgname =elib.getDataFromExcel("org",1, 2)+jlib.getRandomNumber();
		String ShipAddress =elib.getDataFromExcel("org",1, 3);	
		String phoneNumber =elib.getDataFromExcel("org",7, 3);	
		
	   Homepage hp=new Homepage(driver);
	   hp.getOgelink().click();
		 	   
		//step3:click on creat organization buttonphoneNumber
	   Organizationspage cnp=new Organizationspage(driver);
	   cnp.getCreateNewOrgBtn().click();
		
		//step4:enter all the details and create new organization
	   CreatingnewOrganizationpage cnop=new CreatingnewOrganizationpage(driver);
	   cnop.createOrg(orgname, ShipAddress,phoneNumber);
	   
	   String actPhoneNumber = driver.findElement(By.id("dtlview_Phone")).getText();
	   if(actPhoneNumber.equals(phoneNumber)) {
	   	System.out.println(phoneNumber +"information is created ==PASS");
	   }else {
	   	System.out.println(phoneNumber +"information is created ==FAIL");	
	   	}
		}

		
		@Test (groups="regressionTest")
		public void CreateOrganizationWithIndustriesTest() throws Throwable, Exception {
			
			//read testScript data from excel file
			String orgname =elib.getDataFromExcel("org",1, 2)+jlib.getRandomNumber();
			String ShipAddress =elib.getDataFromExcel("org",1, 3);
			String industry =elib.getDataFromExcel("org",4, 3);	
			String type =elib.getDataFromExcel("org",4, 4);	
						
		   Homepage hp=new Homepage(driver);
		   hp.getOgelink().click();
			 	   
			//step3:click on creat organization button
		   Organizationspage cnp=new Organizationspage(driver);
		   cnp.getCreateNewOrgBtn().click();
			
			//step4:enter all the details and create new organization
		   CreatingnewOrganizationpage cnop=new CreatingnewOrganizationpage(driver);
		   cnop.createOrg(orgname, ShipAddress,industry,type);
			
			//verify Header msg Expected result
		     String actIndustries = driver.findElement(By.id("dtlview_Industry")).getText();
		     if(actIndustries.equals(industry)) {
		     System.out.println(industry +"information is verified ==PASS");
		     }else {
		     System.out.println(industry +"information is not verified ==FAIL");	
		     }

		     String actType = driver.findElement(By.id("dtlview_Type")).getText();
		     if(actType.equals(type)) {
		     System.out.println(type +"information is verified ==PASS");
		     }else {
		     System.out.println(type +"information is not verified ==FAIL");	
		     }  
	}
}
