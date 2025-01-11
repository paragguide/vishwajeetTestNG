package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import static utility.Report.*;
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
	  
	 // Assert.assertEquals(title,exptitle,"Page title not match"); // hard assertion -> prog stops
	  
	  softassert.assertEquals(title,exptitle); // soft assert does not stop prog
	  
	  signin.click();
	  userid.sendKeys("paragguide@yahoo.co.in");  // correct user id
	  ctnbtn.click();
	      try {
	String m =  err1.getText();
	System.out.println(m);
	Assert.fail("error showing when uid is correct");
	
	
	
	test.log(Status.FAIL, MarkupHelper.createLabel("error showing when uid is correct", ExtentColor.RED));
	
	      }
	      catch(Exception e)
	      {
	    	  // when error message not displayed
	    	  test.log(Status.PASS, MarkupHelper.createLabel("uid is correct", ExtentColor.GREEN));
	    		
	      }
  }
  
  @Test(priority=2,dependsOnMethods={"userid"},groups="login")
  public void password()
  {
	  test = report.createTest("Password test");
	  password.sendKeys("RMinfotech12#&&");  // right
	  submit.click();
	      /*
	     try {
	  err2.getText();
	  Assert.fail("error showing when password is correct");
	 test.log(Status.FAIL, MarkupHelper.createLabel("error showing when password is correct", ExtentColor.RED));
		
	     }
	     catch(Exception e)
	     {
	    	 // when password is right..
	    	 test.log(Status.PASS, MarkupHelper.createLabel("password is correct", ExtentColor.GREEN));
	     }  */
	  
	 String title = driver.getTitle();
	 String exptitle = "Amazon Business23";
	 
	// Assert.assertEquals(title,exptitle);
	 
	 softassert.assertEquals(title, exptitle);
  }
}
