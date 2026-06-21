package core;

import static utility.Report.generateReport;
import static utility.Report.report;
import static utility.Report.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.SkipException;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

public class Page 
{
	public static WebDriver driver = null;
	public SoftAssert softassert = null;
	
  @Parameters({"browser","url","reportname","testname","key"})
  @BeforeTest
  public void beforeTest(String browser,String url,String reportname,String testname,String key) 
  {
	  if(!Boolean.parseBoolean(key))
	  {
		  throw new SkipException("skip test "+testname);
	  }
	  else
	  {
		  // initialize report..
		  generateReport(testname,reportname);
		  // launch browser, url..
		  
		  if(browser.equalsIgnoreCase("chrome"))
			{
				driver = new ChromeDriver();
				System.out.println("hii..");
			}
			else if(browser.equalsIgnoreCase("edge"))
			{
				driver = new EdgeDriver();
			}
			else if(browser.equalsIgnoreCase("firefox"))
			{
				driver = new FirefoxDriver();
			}
			else if(browser.equalsIgnoreCase("profile"))
			{
				ChromeOptions options = new ChromeOptions();
				options.addArguments("user-data-dir=C:\\Users\\Parag Saxena\\AppData\\Local\\Google\\Chrome\\User Data");
				options.addArguments("profile-directory=Default");   // options.addArguments("profile-directory=Profile 1");
							
				driver = new ChromeDriver(options);
			}
		  
		      // initialize soft assert
		    softassert = new SoftAssert();
		  
			driver.get(url);
			
			// add message in report..
			test.log(Status.PASS, MarkupHelper.createLabel("Browser "+browser+" url "+url+" opens", ExtentColor.GREEN));
			
			// to read external xpath...
			
			PageFactory.initElements(driver, this);
			
			// implicit wait.. one common wait time
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			
			driver.manage().window().maximize(); // full screen

	  }
  }

  @AfterTest
  public void afterTest() 
  {
	  softassert.assertAll(); // report all errors at testng report
	  report.flush();  // to close report
	  driver.quit();  // to close all open tabs  and browser
	  
  }

}
