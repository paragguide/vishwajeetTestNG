package testcases;

// import static core.Hook.productlink;
// import static core.Hook.searchtxtbox;
// import static core.Page.driver;
import static utility.MakeConnectionPOI.getData;
import static utility.Report.report;
import static utility.Report.test;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import core.Hook;

//If using @BeforeMethod in Page.java do not extend Page or Hook because i do not want to open browser again
public class ShopTest extends Hook
{
  @Test(dataProvider = "getProducts",dependsOnGroups= {"login"})
  public void searchproduct(String productname) throws Exception 
  {
	  test = report.createTest("product search");
	  
	  searchtxtbox.clear();
	  searchtxtbox.sendKeys(productname);
	  
	  Actions a = new Actions(driver);
	  a.sendKeys(Keys.ENTER).perform();
	  
	  test.log(Status.PASS, MarkupHelper.createLabel("searching .."+productname, ExtentColor.GREEN));
  	      
	 Iterator <WebElement> it =  productlink.iterator(); // multiple elements 71 links
	 
	// while(it.hasNext())
	// {
	 for(int x=0; x < 2; x++)
	 {
		 WebElement link = it.next(); 
		 
		 System.out.println(link.getText()); 
		 
		 link.click(); // new tab
		   Thread.sleep(4000);
		   
		Set <String> tabs =    driver.getWindowHandles();
		Iterator <String> i =  tabs.iterator();
		
		String searchresulttab = i.next();  // tab 1
		
		String producttab = i.next();  // tab 2
		
		driver.switchTo().window(producttab);  // change focus to producttab
		
	String price =	driver.findElement(By.xpath("(//span[@class = 'a-price-whole'])[1]")).getText();
		System.out.println("price "+price);
		 driver.close(); // close current tab 2
		 
		driver.switchTo() .window(searchresulttab); // change focus to searchresulttab
	 }  /**/
  }
  
  @DataProvider
  public String[][] getProducts() throws Exception
  {
	  return  getData("AmazonLogin","Sheet2");
  }
}
