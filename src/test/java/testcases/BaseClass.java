package testcases;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public WebDriver driver;
	public WebDriverWait mywait;
	
	@BeforeClass
	public void setUp() throws IOException
	{
		
		Map<String, Object> prefs = new HashMap<>();
        
        // Disable the "Save Password?" and "Change your password?" pop-ups
        prefs.put("credentials_enable_service", false); // Disables the "Save Password" bubble
        prefs.put("profile.password_manager.enabled", false); // Disables the password manager
        prefs.put("profile.password_manager_leak_detection", false); // Disables the data breach warning
        prefs.put("profile.default_content_setting_values.notifications", 2);
        // Create ChromeOptions object and set the experimental options (prefs)
        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);
        
        // Optional: Add argument to start maximized for better visibility
        options.addArguments("--start-maximized"); 
        
//		ChromeOptions options=new ChromeOptions();
//		options.setAcceptInsecureCerts(true);
//		EdgeOptions opt=new EdgeOptions();
//		opt.setAcceptInsecureCerts(true);
		
//		FileReader file=new FileReader("./src//test//resources//config.properties");
//		p=new Properties();
//		p.load(file);
//		switch(bro)
//		{
//		case "chrome":
		driver= new ChromeDriver(options);
		mywait= new WebDriverWait(driver, Duration.ofSeconds(8));
//		case "edge":driver= new EdgeDriver(opt);break;
//		default:System.out.println("Invalid browser");return;
//		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.get("https://veenoapp.ameyoemerge.in:8443/app/?campaign=316#!LiveMonitoring");
		driver.manage().window().maximize();
	}
	@AfterClass
	public void tearDown()
	{
		driver.quit();
	}
	
//	public String randomString()
//	{
//		String generateStr= RandomStringUtils.randomAlphabetic(5);
//		return generateStr;
//	}
//	
//	public String randomNumber()
//	{
//		String generateNum= RandomStringUtils.randomNumeric(5);
//		return generateNum;
//	}
}
