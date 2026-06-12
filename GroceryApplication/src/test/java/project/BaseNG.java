package project;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import utilities.ScreenshotUtility;

public class BaseNG {
	
	public WebDriver driver;  //to launch browser
	Properties prop;
	FileInputStream fio;
	
	@BeforeMethod(alwaysRun = true)
	@Parameters("browsers")
	public void initialisebrowser(String browsers) throws IOException
	{
		prop=new Properties();
		fio=new FileInputStream(Constant.CONFIGFILE);
		prop.load(fio); //load method to load the url and load is a method inside properties class
		if(browsers.equalsIgnoreCase("chrome"))
		{
			driver=new ChromeDriver();
		}
		else if(browsers.equalsIgnoreCase("firefox"))
		{
			driver=new FirefoxDriver();
		}
		else if(browsers.equalsIgnoreCase("edge"))
		{
			driver=new EdgeDriver();
		}
		
		//driver= new FirefoxDriver();
		driver.get(prop.getProperty("URL")); // to launch url using get method from webdriver interface reference variable 
		driver.manage().window().maximize(); // to maximize page using  methods from webdriver interface reference variable 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //adding implicit wait calling Duration class and calling ofseconds method
		
	}
	@AfterMethod(alwaysRun = true)
	public void closeBrowser(ITestResult itestresult) throws IOException{ 
			if(itestresult.getStatus()==ITestResult.FAILURE) { 
				ScreenshotUtility screenshotutility=new ScreenshotUtility(); 
				screenshotutility.getScreenshot(driver, itestresult.getName()); 
			} 
			 // driver.close(); 
			//driver.quit(); 
		}

}


