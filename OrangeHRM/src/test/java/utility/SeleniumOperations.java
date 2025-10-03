package utility;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import mapping.ConfigReader;

public class SeleniumOperations
{
    public static ConfigReader config;
    public static WebDriver driver = null;

    // Browser Launch
    public static void BrowserLaunch(Object[]inputParameters)
    {
    	try {
    		String browserName=(String) inputParameters[0];
    		
    		if(browserName.equalsIgnoreCase("chrome"))
    		{
              config=new ConfigReader();
            System.setProperty("webdriver.chrome.driver", config.getDriverPathChrome());
                driver=new ChromeDriver();
                driver.manage().window().maximize();
                driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
                
    		}
    		else if(browserName.equalsIgnoreCase("firefox"))
    		{
    			System.setProperty("webdriver.gecko.driver", config.getDriverPathFireFox());
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitlyWait()));
      
    }
    	}catch(Exception e)
    	{
    		System.out.println(e);
    	}
    }
    	

    // OpenApplication
    public static void openApplication()
    {
    	try
    	{
    		
    	driver.get(config.getApplicationUrl());
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitlyWait()));
        }
catch(Exception e)
    	{
	       System.out.println(e);
    	}
    }
    // SendTextonUi
    public static void sendText(Object[]inputParameters)
    {
    	try
    	{
    	String xpath=(String)inputParameters[0];
    	String text=(String)inputParameters[1];
        driver.findElement(By.xpath(xpath)).sendKeys(text);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitlyWait()));
    
    }
    catch(Exception e)
	{
       System.out.println(e);
	}
    }
    //click
    public static void clickonElement(Object[]inputParameters)
    {
       try
       {
    	String xpath=(String)inputParameters[0];
        driver.findElement(By.xpath(xpath)).click();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitlyWait()));
    }
    
    catch(Exception e)
	{
       System.out.println(e);
	}
    }
    // validation
    public static void validation(Object[]inputParameters)
    {
    	try
    	{
    		
    		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(config.getImplicitlyWait()));
    		    
    
    		String givenText=(String)inputParameters[0];
    	    String xpath=(String)inputParameters[1];
    	
    	String capturedText=driver.findElement(By.xpath(xpath)).getText();
    
    	if(givenText.equalsIgnoreCase(capturedText))
    	{
    	System.out.println("test case Pass");
    	}
    	else
    	{
    	System.out.println("test case Fail");	
    	}
    		
    		
        }
    	 catch(Exception e)
    	{
           System.out.println(e);
    	}
	
    }


    	
  }