package trial;

import java.awt.Desktop.Action;
import java.sql.Driver;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Demo1
{
private static final String Actions = null;
private static org.openqa.selenium.interactions.Actions act;

@SuppressWarnings("deprecation")
public static void main(String[] args) throws InterruptedException
{
	System.setProperty("webdriver.crome.driver","E:\\Automation Support 2025\\chromedriver.exe");
	ChromeDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

     driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
     
       //Enter Username
     driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin");
      //Enter Password
     driver.findElement(By.xpath("//*[@type='password']")).sendKeys("admin123");
     //Click on Submit
     driver.findElement(By.xpath("//*[@type='submit']")).click();
     
     Thread.sleep(4000);
     //Click on Admin
     driver.findElement(By.xpath("//*[@role='presentation'][2]")).click();
     
     //click on add user
       //Thread.sleep(3000);
     driver.findElement(By.xpath("//*[@type='button'][6]")).click();
     
     //Select Admin(1st dropdown)
     WebElement a= driver.findElement(By.xpath("(//*[@class='oxd-select-text--after'])[1]"));
    		 
    	Actions act=new Actions(driver);	
    		 
    		 act.moveToElement(a).click().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
    		 
     //Select Enabled(2nd dropdown)

    	 WebElement b= driver.findElement(By.xpath("(//*[@class='oxd-select-text--after'])[2]"));	 
    		 
    	 act.moveToElement(a).click().sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER).build().perform();
    	 
     // Select Password
    	 
         driver.findElement(By.xpath("//*[@type='password'][1]")).sendKeys("addd@123"); 
         
     // Enter Name


    	 WebElement c= driver.findElement(By.xpath("//*[@placeholder='type for hints...']"));	
    	 
    	 act.moveToElement(a).click().sendKeys("sa").build().perform();
    	 
    	 
    	 Thread.sleep(3000);
    	 act.sendKeys(Keys.ARROW_DOWN).build().perform();
     	
    	 Thread.sleep(3000);
    	 act.sendKeys(Keys.ENTER).build().perform();
     	
    	 
    	 //enter Username
    	   driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]")).sendKeys("richha123");
    	    
    	   //confirm Password
    	     driver.findElement(By.xpath("(//*[@type='password'])[2]")).sendKeys("Richha@123");
    	     
    	   //Submit
    	     driver.findElement(By.xpath("//*[@type='submit']")).click();
    	     
         
    		 
     }

	
	
}
