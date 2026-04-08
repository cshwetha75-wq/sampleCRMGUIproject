package com.comcast.crm.generic.webdriverutility;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

import org.testng.annotations.Test;

public class JavaUtility {
	
	public int getRandomNumber() {
	Random random=new Random();
int	randomNumber=random.nextInt(5000);
		return randomNumber;
		
	}
	public String getSystenDateYYYYDDMM() {
	Date dateobj= new Date();
		SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd");
		String date=sdf.format(dateobj);		
		return date;
		
	}
	public String getRequiredDateYYYYDDMM(int days)  {
		
SimpleDateFormat sim=new SimpleDateFormat("yyyy-MM-dd");
Calendar cal = Calendar.getInstance(); 
cal.add(Calendar.DAY_OF_MONTH, days);
  String endDate  = sim.format(cal.getTime());		
		return endDate;
			
	}
	
	@Test
	public void sample() {
		
		System.out.println(getRequiredDateYYYYDDMM(30));
	}
}
