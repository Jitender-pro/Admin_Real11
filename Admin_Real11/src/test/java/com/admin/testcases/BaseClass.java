package com.admin.testcases;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.apache.log4j.PropertyConfigurator;
import org.apache.log4j.xml.DOMConfigurator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.admin.utilities.ReadConfig;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	ReadConfig readConfig = new ReadConfig();
	
	public String baseURL = readConfig.getApplicationURL();
	public String email = readConfig.getEmailAddress();
	public String password = readConfig.getPassword();
	public String browser = readConfig.getBrowser();
	public static WebDriver driver;
	
	public static Logger logger; // use for log file data
	
	@BeforeClass
	public void setup()
	{
		logger =LogManager.getLogger("Admin_Real11");
		PropertyConfigurator.configure("log4j2.properties"); //Use for properties file
		DOMConfigurator.configure("log4j2.xml"); //Use for XML file
		 
		//launch browser
		switch(browser.toLowerCase())
		{
	    case "chrome":
	        WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
	        break;

			
		case "msedge":
			WebDriverManager.edgedriver().setup();
			driver = new EdgeDriver();
			break;

		case "firefox":
			WebDriverManager.firefoxdriver().setup();
			driver = new FirefoxDriver();
			break;
		default:
			driver = null;
			break;

		}
		 JavascriptExecutor js = (JavascriptExecutor)driver;  
		 js.executeScript("scrollBy(0, 4500)");  
		
		//to maximize the window
		 driver.manage().window().maximize();
		
		 //Implicit wait of 10sec
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 
		 //open URL
		 driver.get(baseURL);
		 logger.info("URL is Opened");    /// for log information
		
	}
	
	@AfterClass
	public void tearDown()
	{
		driver.quit();
		
		}
	
	//user method to capture screen shot
	public void captureScreenShot(WebDriver driver,String testName) throws IOException
	{
			//step1: convert webdriver object to TakesScreenshot interface
			TakesScreenshot screenshot = ((TakesScreenshot)driver);
			
			//step2: call getScreenshotAs method to create image file
			
			File src = screenshot.getScreenshotAs(OutputType.FILE);
			
			File dest = new File(System.getProperty("user.dir") + "//Screenshot//" + testName + ".png");
		
			//step3: copy image file to destination
			FileUtils.copyFile(src, dest);
	}
		

}