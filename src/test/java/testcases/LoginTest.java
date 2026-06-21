package testcases;

import static utility.Report.report;
import static utility.Report.test;

import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import core.Hook;

public class LoginTest extends Hook
{
  @Test(priority=1,groups="login")
  public void userid() 
  {
	  test = report.createTest("Userid test");
	  
	  String title = driver.getTitle();  // actual title
	  System.out.println("actual "+title);
	  String exptitle = "Amazon Signin"; // expected title
	  System.out.println("exptitle  "+exptitle);
	  
	//  Assert.assertEquals(title,exptitle,"Page title not match"); // hard assertion -> program stops
	  
	  softassert.assertEquals(title,exptitle,"Page title not match"); // soft assert does not stop program
	  
	  signin.click();
	  userid.sendKeys("paragguide@yahoo.co.in");  // correct user id
	  ctnbtn.click();
	      try {
	String m =  err1.getText(); // if error message not come -> xpath will give error
	System.out.println("userid error : "+m);
	//Assert.fail("error showing when uid is correct");
	
	//Assert.assertNull(m); // true -> fail and stop
	
	//Assert.assertNotNull(m);
	
	softassert.assertNull(m);  // true -> fail
	
	test.log(Status.FAIL, MarkupHelper.createLabel("error showing when uid is correct", ExtentColor.RED));
	
	      }
	      catch(Exception e)
	      {
	    	  // when error message not displayed
	    	  test.log(Status.PASS, MarkupHelper.createLabel("uid is correct", ExtentColor.GREEN));
	    		
	      }
  }
  
  @Test(priority=2,dependsOnMethods={"userid"},groups="login")
  public void password() throws Exception
  {
	  test = report.createTest("Password test");
	  Thread.sleep(6000);
	  Actions a = new Actions(driver);
	  
	  a.moveToElement(password).click().sendKeys("GaneshShreshth12#&").build().perform();
	  
	  //password.sendKeys("RMinfotech12#&&");  // right
	  submit.click();
	      
	     try {
	  err2.getText();
	  Assert.fail("error showing when password is correct");  // password incorrect then stop
	 test.log(Status.FAIL, MarkupHelper.createLabel("error showing when password is correct", ExtentColor.RED));
		
	     }
	     catch(Exception e)
	     {
	    	 // when password is right..
	    	 test.log(Status.PASS, MarkupHelper.createLabel("password is correct", ExtentColor.GREEN));
	     }  
	  
	// String title = driver.getTitle();
	// String exptitle = "Amazon Business23";
	 
	// Assert.assertEquals(title,exptitle);
	 
	// softassert.assertEquals(title, exptitle);
  }
}
