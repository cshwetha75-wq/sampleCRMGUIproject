package practive.test;

import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepositoryutility.Loginpage;

/**  
 * *test class for Contact module 
 * @author Shwetha 
 */




public class SearchContactTest extends BaseClass{
	
	
	/**
	 * scenario : login()==>navigateContact==>createcontact()==verify 
	 */
  @Test
  public void searchcontactTest() {
	/*step1 : login to app*/
	  Loginpage lp = new Loginpage(driver);
	  lp.logicToapp("URL", "USERNAME","PASSWORD");
  }
  
}
