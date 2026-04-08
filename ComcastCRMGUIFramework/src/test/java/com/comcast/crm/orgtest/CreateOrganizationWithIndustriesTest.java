package com.comcast.crm.orgtest;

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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateOrganizationWithIndustriesTest {
	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("./configAppData/common1.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		
		String BROWSER=pobj.getProperty("Browser");
		String url=pobj.getProperty("URL");
		String USERNAME=pobj.getProperty("username");
		String PASSWORD=pobj.getProperty("password");
		
//generate the random number
		Random random=new Random();
		int randomInt=random.nextInt(1000);
		
		//read testScript data from excel file
		FileInputStream fis1=new FileInputStream("./testdata/Testscriptdata.xlsx");
		Workbook wb= WorkbookFactory.create(fis1);
		Sheet sh= wb.getSheet("org");
		Row row=sh.getRow(4);
		String orgname=row.getCell(2).toString()+randomInt;
		String industry=row.getCell(3).toString();
		String type=row.getCell(4).toString();
		wb.close();
		
		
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
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		driver.findElement(By.id("submitButton")).click();
		
		//step2:navigate to organization module
		driver.findElement(By.linkText("Organizations")).click();

		//step3:click on "creat organization" button
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		//step4:enter all the details and create new organization
		driver.findElement(By.name("accountname")).sendKeys(orgname);	
		WebElement wesel = driver.findElement(By.name("industry"));
		Select sell=new Select(wesel);
		sell.selectByVisibleText(industry);
		
		
		WebElement wese2 = driver.findElement(By.name("accounttype"));
		Select sell1=new Select(wese2);
		sell1.selectByVisibleText(type);
		driver.findElement(By.name("ship_street")).sendKeys("bangalore");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
//verify the industries and type info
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

		//step5:logout
		driver.quit();
		
		}
	}

