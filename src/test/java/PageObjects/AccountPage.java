package PageObjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountPage extends BasePage{

	public WebDriverWait mywait;
	
	public AccountPage(WebDriver driver)
	{
		super(driver);
		this.mywait= new WebDriverWait(driver, Duration.ofSeconds(8));
	}
	
	@FindBy(xpath="//input[@placeholder='User ID']")
	public WebElement username;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	public WebElement password;
	
	@FindBy(xpath="//button[@automationid='loginButton']")
	public WebElement subBtn;
	
//	public String dashBoard()
//	{
//		return Dashboard.getText();
//	}
//	
//	public void account_drop()
//	{
//		logdrp.click();
//	}
//	
//	public void logout()
//	{
//		logout.click();
//	}
}
