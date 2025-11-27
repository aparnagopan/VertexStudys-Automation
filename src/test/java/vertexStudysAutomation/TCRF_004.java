package vertexStudysAutomation;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TCRF_004 {
	WebDriver driver;
	  
	  @BeforeSuite
	  public void beforeSuite() {
	    
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	  		
	  }
	  
	  @BeforeMethod
	  public void beforeMethod() {
		  driver.get("https://study.vertexstudys.com/pages/register");
	  }
	  
	   @Test
	   public void verifyingEmailWarning() {
		   
	   WebElement email = driver.findElement(By.id("email"));

	   email.sendKeys("abc@");

	   String msg = getBrowserValidationMessage(email, driver);

	   System.out.println(msg);
	   
	   }
	   
	   
	   public String getBrowserValidationMessage(WebElement element, WebDriver driver) {

		    // Attempt to submit the form so the browser triggers validation
		    element.click(); // Focus
		    element.sendKeys(""); // Force blur if needed

		    // Run JavaScript to get the built-in validation message
		    JavascriptExecutor js = (JavascriptExecutor) driver;
		    String message = (String) js.executeScript(
		        "return arguments[0].validationMessage;", element
		    );

		    return message;
		}
	  



@AfterSuite
public void quitBrowser() {
	driver.quit();
}

}

