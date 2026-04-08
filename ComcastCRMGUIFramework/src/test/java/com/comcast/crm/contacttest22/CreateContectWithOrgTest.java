package com.comcast.crm.contacttest22;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateContectWithOrgTest {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\triveni\\OneDrive\\Desktop\\shwetha\\common1.properties");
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
		FileInputStream fis1=new FileInputStream("C:\\Users\\triveni\\OneDrive\\Desktop\\shwetha\\Testscriptdata.xlsx");
		Workbook wb= WorkbookFactory.create(fis1);
		Sheet sh= wb.getSheet("contact");
		Row row=sh.getRow(7);
		String orgname=row.getCell(2).toString()+randomInt;
		String contactlastname=row.getCell(3).getStringCellValue()+randomInt;
		
		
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
		
		//step4:enter all the details and create new organisation
		driver.findElement(By.name("accountname")).sendKeys(orgname);		
		driver.findElement(By.name("ship_street")).sendKeys("bangalore");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	
	//verify header phone number info expected result 
		String headerInfo =	driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerInfo.contains(orgname)) {
			System.out.println(orgname +"header verified ==PASS");
		}else {
			System.out.println(orgname +" header is verified  ==FAIL");	
			}
	
		//step5:navigate to contect modile
		driver.findElement(By.linkText("Contacts")).click();

		//step6:click on "creat organization" button
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		
		//step7:enter all the details and create new organisation
		driver.findElement(By.name("lastname")).sendKeys(contactlastname);		
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();	
		
		//switch to child window
		Set<String>set = driver.getWindowHandles();
		Iterator<String>it = set.iterator();
		
		while (it.hasNext()) {
			String windowID=it.next();
	driver.switchTo().window(windowID);
	
	 String actUrl=driver.getCurrentUrl();
	 if (actUrl.contains("modual=Accounts")) {
   break;		
	}	
}
		
		driver.findElement(By.name("search_text")).sendKeys(orgname);
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+orgname+"']")).click();	
		
		//switch to parent window
		Set<String>set1 = driver.getWindowHandles();
		Iterator<String>it1 = set1.iterator();
		
		while (it1.hasNext()) {
			String windowID=it1.next();
	driver.switchTo().window(windowID);
	
	 String actUrl=driver.getCurrentUrl();
	 if (actUrl.contains("Contacts&action")) {
   break;		
	}	
}
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	
	
//verify header phone numver info esxpected result

		headerInfo =	driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerInfo.contains(contactlastname)) {
			System.out.println(contactlastname +"header verified ==PASS");
		}else {
			System.out.println(contactlastname +" header is verified  ==FAIL");	
			}
		//verify headedr orgname info expected result
		String actorgName = driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if(actorgName.trim().equals(orgname)) {
			System.out.println(orgname +"is created ==PASS");
		}else {
			System.out.println(orgname +"is created ==FAIL");	
			}
					
 
		//step8:logout
		driver.quit();
		
		
	}

}
