 package com.comcast.crm.basetest;

import java.sql.SQLException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.AbstractFileReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.beust.jcommander.Parameter;
import com.comcast.crm.generic.databasesecurity.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.UtilityClassObject;
import com.comcast.crm.objectrepositoryutility.Homepage;
import com.comcast.crm.objectrepositoryutility.Loginpage;

public class BaseClass {
	/*create Object*/
	public DataBaseUtility dblib = new DataBaseUtility();
	public FileUtility flib=new FileUtility();
	public ExcelUtility elib = new ExcelUtility();	
	public JavaUtility jlib=new JavaUtility();
	
	public  WebDriver driver=null;
	public static  WebDriver sdriver=null;
	public static ExtentReports report;
      
		@BeforeSuite(groups={"smokeTest","regressionTest"})
		public void config(){
			System.out.println("====Connect to DB , Report Config====");
			dblib.getDBConnection();
		
		}
		//@Parameters("BROWSER")
		@BeforeClass(groups={"smokeTest","regressionTest"})
		public void configBC() throws Throwable	{
			System.out.println("==Launch the BROWSER==");
	String BROWSER	= flib.getDataFromPropertiesfile("Browser");
    if(BROWSER.equals("chrome")) {
		 driver=new ChromeDriver();
	 }else if(BROWSER.equals("Firefox")) {
			 driver=new FirefoxDriver();
	 } else if(BROWSER.equals("Edge")) {
		 
		 driver=new EdgeDriver(); 
	 }else {
		 driver=new ChromeDriver();
	 }
	 sdriver = driver;
	 UtilityClassObject.setDriver(driver);
		}
		
		@BeforeMethod(groups={"smokeTest","regressionTest"})
		public void configBM() throws Throwable	{
			System.out.println("=Login=");
			String URL	= flib.getDataFromPropertiesfile("url");
			String USERNAME	= flib.getDataFromPropertiesfile("username");
			String PASSWORD	= flib.getDataFromPropertiesfile("password");
			Loginpage lp=new Loginpage(driver);
			lp.logicToapp(URL, USERNAME, PASSWORD);
		}
		
		@AfterMethod(groups={"smokeTest","regressionTest"})
		public void configAM()	{
			System.out.println("=Logout=");
			Homepage hp=new Homepage(driver);
			hp.logout();
		}
		@AfterClass(groups={"smokeTest","regressionTest"})
		public void configAC()	{
			System.out.println("==close the BROWSER==");
driver.quit();
		}
		@AfterSuite(groups={"smokeTest","regressionTest"})
		public void configAS() throws SQLException {
			System.out.println("====close DB , Report back====");
			dblib.closedbconnection();
			
		}
	}

