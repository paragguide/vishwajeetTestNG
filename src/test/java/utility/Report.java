package utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class Report 
{
	
	public static ExtentReports report = null;
	public static ExtentSparkReporter spark = null;
	public static ExtentTest test = null;
	
    public static void generateReport(String testname,String reportname)
    {
    	String path = System.getProperty("user.dir")+"//src//test//java//reports//"+reportname+".html";
    	report = new ExtentReports();
    	spark = new ExtentSparkReporter(path);
    	spark.config().setTheme(Theme.STANDARD);
    	spark.config().setDocumentTitle(testname);
    	spark.config().setReportName(reportname);
    	
    	report.attachReporter(spark);
    	test = report.createTest(reportname);
    }
	

}
