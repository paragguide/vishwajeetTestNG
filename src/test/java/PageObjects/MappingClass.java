package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MappingClass extends BasePage{
WebDriver driver;
	
	public MappingClass(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//i[@automationid='supervisorMenuIcon']")
	public WebElement sideMen;
	
	@FindBy(xpath="//span[@title='UnivoOutboundVoiceProcess']")
	public WebElement expandBtn;
	
	@FindBy(xpath="//span[@title='Inorganic_OB']")
	public WebElement inorgOpt;
	
	@FindBy(xpath="//a[@automationid='supervisorManageTab']")
	public WebElement manageMen;
	
	@FindBy(xpath="//a[@automationid='leadManagementTabLink']")
	public WebElement leadMana;
	
	@FindBy(id="gwt-uid-3107")
	public WebElement searTxt;
}
