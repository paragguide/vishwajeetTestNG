package core;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Base 
{
	
	public WebDriver driver;
	public WebDriverWait mywait;
	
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
        options.addArguments("user-data-dir=C:\\Users\\Parag Saxena\\AppData\\Local\\Google\\Chrome\\User Data");
        options.addArguments("--profile-directory=Default");
        //options.addArguments("--headless", "--disable-gpu", "--no-sandbox", "--disable-dev-shm-usage");
        options.setExperimentalOption("prefs", prefs);
        
        // Optional: Add argument to start maximized for better visibility
        options.addArguments("--start-maximized"); 
        

		options.setAcceptInsecureCerts(true);
		
//		EdgeOptions opt=new EdgeOptions();
//		opt.setAcceptInsecureCerts(true);
		
//		FileReader file=new FileReader("./src//test//resources//config.properties");
//		p=new Properties();
//		p.load(file);
//		switch(bro)
//		{
//		case "chrome":
		
      //  WebDriverManager.chromedriver().setup();
      //  System.setProperty("webdriver.chrome.driver", "D:\\lenovo-D\\browserdrivers\\chromedriver.exe");
	//	driver= new ChromeDriver(options);
        
        driver = new ChromeDriver();
		mywait= new WebDriverWait(driver, Duration.ofSeconds(8));
//		case "edge":driver= new EdgeDriver(opt);break;
//		default:System.out.println("Invalid browser");return;
//		}
		
	//	driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.get("https://www.gmail.com/");
	//	driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("rm infotech");
	}


	public static void main(String[] args) throws Exception 
	{
		Base b = new Base();
		b.setUp();

	}

}
