package PageObjects;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // --- Side Menu ---
    @FindBy(xpath = "//i[@automationid='supervisorMenuIcon']")
    public WebElement sideMen;

    @FindBy(xpath = "//*[@id='ameyo-body']/div[4]/div/div/main/div[3]/div/div[1]/div[1]/nav/div/div/div/a[1]/span")
    public WebElement navResetBtn;

    // *** MATCHING OLD FILE: Generic Search List ***
    @FindBy(xpath = "//input[@placeholder='Search']")
    public List<WebElement> searTxt;

    // Expand Icon
    @FindBy(xpath = "//span[@title='UnivoOutboundVoiceProcess']/preceding-sibling::span")
    public WebElement processTreeExpand;

    @FindBy(xpath = "//span[@title='Inorganic_OB']")
    public WebElement inorgOpt;

    @FindBy(xpath = "//span[@title='Organic_OB']")
    public WebElement orgOpt;

    // --- Tabs ---
    @FindBy(xpath = "//a[@automationid='supervisorManageTab']")
    public WebElement manageMen;

    // Fallback Text
    @FindBy(xpath = "//a[contains(text(),'Manage')]")
    public WebElement manageMenText;

    @FindBy(xpath = "//a[@automationid='leadManagementTabLink']")
    public WebElement leadMana;

    @FindBy(xpath = "//a[contains(text(),'Lead Management')]")
    public WebElement leadManaText;

    // --- Main Content ---
    @FindBy(xpath = "//button[contains(@class,'search-widget')]")
    public List<WebElement> searBtn; // Changed to List to handle multiple

    //@FindBy(xpath = "//div[contains(@class,'Dialog')]//table//tbody//tr")
    @FindBy(xpath = "/html/body/div[4]/div/div/main/div[3]/div/div[3]/div/div[2]/div/div[3]/div[2]/div[2]/div/div[1]/div[2]/div[2]/div/div/div[3]/section/div/table/tbody/tr")
    public List<WebElement> assignedUserRows;

    @FindBy(xpath = "//div[contains(@class,'Dialog')]//button[contains(@class,'close')] | //div[contains(@class,'Dialog')]//i[contains(@class,'close')]")
    public WebElement modalCloseBtn;

    @FindBy(xpath = "//button[text()='Yes' or contains(text(),'Proceed')]")
    public WebElement proceedYesBtn;

    @FindBy(xpath = "//*[@id='automationButton1'] | //button[text()='Ok']")
    public WebElement forceLoginOkBtn;

    @FindBy(tagName = "iframe")
    public List<WebElement> allIframes;

    // --- Frame Anchors ---
    @FindBy(xpath = "//div[contains(text(),'Contact Lead List')] | //span[contains(text(),'Contact Lead List')] | //th[contains(text(),'User Mapping')]")
    public List<WebElement> frameAnchors;

    public WebElement getUserMappingLink(String leadName) throws Exception
    {
      //  WebElement t = driver.findElement(By.xpath("//tr[.//td[contains(text(),'"+leadName+"')]]//td[last()]//*[string-length(text()) > 0]"));
   
    	WebElement t = driver.findElement(By.xpath("//html/body/div[4]/div/div/main/div[3]/div/div[3]/div/div[2]/div/div[2]/div/div/div[3]/section/div/table/tbody/tr/td[13]/div/a/span"));
    	System.out.println("mapping link xpath "+t);
        return t;
    }
}