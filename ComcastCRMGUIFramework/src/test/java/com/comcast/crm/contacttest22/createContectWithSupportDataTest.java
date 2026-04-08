package com.comcast.crm.contacttest22;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class createContectWithSupportDataTest {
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
		Row row=sh.getRow(4);
		String lastname=row.getCell(2).toString()+random;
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
		driver.findElement(By.linkText("Contacts")).click();

		//step3:click on "creat organization" button
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		
		//step4:enter all the details and create new organization
		   
		Date  dataobj  =new	Date();
	      
	        SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
	        String startDate =sim.format(dataobj);        
		 //	System.out.println(startDate);	 
		 	
	        Calendar cal=sim.getCalendar();
	        cal.add(Calendar.DAY_OF_MONTH,30);
	        String endDate = sim.format(cal.getTime());
		//System.out.println(endDate);
		
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys(startDate);
		
		driver.findElement(By.name("support_end_date")).clear();
		driver.findElement(By.name("support_end_date")).sendKeys(endDate);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
	

String actStartDate = driver.findElement(By.id("dtlview_Support Start Date")).getText();
 if(actStartDate.equals(startDate)) {
	System.out.println(startDate +"information is created ==PASS");
}else {
	System.out.println(startDate +"information is created ==FAIL");	
	}
 
 String actEndDate = driver.findElement(By.id("dtlview_Support End Date")).getText();
 if(actEndDate.equals(endDate)) {
	System.out.println(endDate +"information is created ==PASS");
}else {
	System.out.println(endDate +"information is created ==FAIL");	
	}
	
		//step5:logout
		driver.quit();
	}
}

	
	


