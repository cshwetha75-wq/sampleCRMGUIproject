package com.comcast.crm.orgtest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.CreatingnewOrganizationpage;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.Loginpage;
import com.comcast.crm.objectrepositoryutility.OrganizationInfopage;
import com.comcast.crm.objectrepositoryutility.Organizationspage;

public class DeleteOrgTest {
	public static void main(String[] args) throws Throwable {
		/* Create Object*/
		FileUtility flib=new FileUtility();
		ExcelUtility elib = new ExcelUtility();	
		JavaUtility jlib=new JavaUtility();
		WebDriverUtility wlib=new WebDriverUtility();
		
		String BROWSER=flib.getDataFromPropertiesfile("Browser");
		String url=flib.getDataFromPropertiesfile("URL");
		String USERNAME=flib.getDataFromPropertiesfile("username");
		String PASSWORD=flib.getDataFromPropertiesfile("password");
		
		
		//read testScript data from excel file
		String orgname =elib.getDataFromExcel("contact",2, 2)+jlib.getRandomNumber();
		String ShipAddress =elib.getDataFromExcel("org",1, 3);
		
		
	    WebDriver driver=null;
		
	    if(BROWSER.equals("chrome")) {
			 driver=new ChromeDriver();
		 }else if(BROWSER.equals("Firefox")) {
				 driver=new FirefoxDriver();
		 } else if(BROWSER.equals("Edge")) {
			 driver=new EdgeDriver(); 
		 }else {
			 driver=new ChromeDriver();
		 }
		
	    //step1:login to app
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	    driver.get(url);
	   Loginpage lp=new Loginpage(driver);
	   lp.logicToapp(USERNAME, PASSWORD, null);
	   
	 //  step2:Navigate to organisation module
		
	   Homepage hp = new Homepage(driver);
	   hp.getOgelink().click();	   
			   
		//step3:click on creat organization button
	   Organizationspage cnp=new Organizationspage(driver);
	   cnp.getCreateNewOrgBtn().click();
		
		//step4:enter all the details and create new organization
	   CreatingnewOrganizationpage cnop=new CreatingnewOrganizationpage(driver);
	   //cnop.createOrg(orgname);
	 //  cnop.createOrg(orgname, ShipAddress);
		
		//verify Header msg Expected result
	   OrganizationInfopage oip = new OrganizationInfopage(driver);
	     String actOrgName =oip.getHeaderMsg().getText();
		if (actOrgName.contains(orgname)) {
			System.out.println(orgname+"name is verified ==PASS");
		}else {
				System.out.println(orgname+"name is verified ==FAIL");
			}
		
		//go back to Organizations Page
		   hp.getOgelink().click();	   

		
		//search for Organization
cnp.getSearchEdit().sendKeys(orgname);
wlib.select(cnp.getSearchDD(),"Organization Name");
cnp.getSearchBtn().click();

//In dynamic webtable select and delete org
driver.findElement(By.xpath("//a[text()='"+orgname+"']/../../td[8]/a[text()='del']")).click();

	   
		
//a[text()='Shobha_3805']
		
		//step5:logout
		
	//	hp.logout();
	
		 
		//driver.quit();
	}
	
}
