package com.comcast.crm.generic.webdriverutility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {
	
	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
public void waidForElementPresent(WebDriver driver,WebElement element) {
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	wait.until(ExpectedConditions.visibilityOf(element));
}


public void switchToTabOnURL(WebDriver driver,String partialURL) {
	Set<String>set = driver.getWindowHandles();
Iterator<String> it	=set.iterator();
 
while (it.hasNext()) {
	String windowID= it.next();
	driver.switchTo().window(windowID);
	
	String actULR=driver.getCurrentUrl();
	if (actULR.contains(partialURL)) {
		break;
	}
  }
}
	public void switchToTabOnTitle(WebDriver driver,String partialTitle) {
		Set<String>set = driver.getWindowHandles();
	Iterator<String> it	=set.iterator();
	 
	while (it.hasNext()) {
		String windowID= it.next();
		driver.switchTo().window(windowID);
		
		String actULR=driver.getTitle();
		if (actULR.contains(partialTitle)) {
			break;

       }
     }
  }
	
	public void switchToFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
		
	}
	public void switchToframe(WebDriver driver,String nameID) {
		driver.switchTo().frame(nameID);
	}
	public void switchToframe(WebDriver driver,WebElement element) {
		driver.switchTo().frame(element);
	}
	
	public void switchToAlertAccept(WebDriver driver) {
	driver.switchTo().alert().accept();
	}
	public void switchToAlertCancle(WebDriver driver) {
	driver.switchTo().alert().dismiss();

	}
	public void select(WebElement element,String text) {
		Select sel = new Select(element);
		sel.selectByVisibleText(text);
	}
	public void select(WebElement element,int index) {
		Select sel = new Select(element);
		sel.selectByIndex(index);
	}
	
	public void mousemoveOnElement( WebDriver driver , WebElement element) {
Actions act = new Actions(driver);
act.moveToElement(element).perform();

	}
	public void Doubleclick(WebDriver driver,WebElement element) {
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
}
