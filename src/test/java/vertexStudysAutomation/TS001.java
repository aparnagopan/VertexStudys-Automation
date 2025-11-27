package vertexStudysAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TS001 {
	WebDriver driver;
		  
	  @BeforeSuite
	  public void beforeSuite() {
	    
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	  		
	  }
	  
	  @BeforeMethod
	  public void beforeMethod() {
		  driver.get("https://study.vertexstudys.com/index");
	  }
	 
     @Test
      public void contactButtonTC_UI001() {
	  
	  WebElement contactButton=driver.findElement(By.xpath("//a[@href='pages/contact.php']"));
	  contactButton.click();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  String currentURL= driver.getCurrentUrl();
	  String contactPageURL="https://study.vertexstudys.com/pages/contact";
	  
	  if(currentURL.equals(contactPageURL)) {
		  System.out.println("Clicking the Contact button navigated to correct webpage ");
	  }
	  else {
		  System.out.println("Contact button is not working ");		  
	  }
  }
  
      @Test
      public void loginButtonTC_UI002() {
	  
	  WebElement loginButton=driver.findElement(By.xpath("//a[@href='pages/login.php']"));
	  loginButton.click();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	  String currentURL= driver.getCurrentUrl();
	  String loginPageURL="https://study.vertexstudys.com/pages/login";
	  
	  Assert.assertEquals(currentURL, loginPageURL);
	  
	    }
	  
  	  @Test
	  public void registerButtonTC_UI003() {
		  
		  WebElement registerButton=driver.findElement(By.xpath("//a[@href='pages/register.php']"));
		  registerButton.click();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		  String currentURL= driver.getCurrentUrl();
		  String registerPageURL="https://study.vertexstudys.com/pages/register";
		  
		  Assert.assertEquals(currentURL, registerPageURL);
		  
		  }
 

     @AfterSuite
     public void afterSuite() {
	  driver.quit();
  }

}
