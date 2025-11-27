package vertexStudysAutomation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class TCRF_003 {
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
	  public void verifyRegisterFormWithoutFillingWarning() {
		  
		  driver.findElement(By.xpath("//button[@name='register']")).click();
		  
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		  
		   String expectedFullNameWarning ="Full name is required.";
		   String expectedEmailWarning="Email is required.";
		   String expectedPasswordWarning="Password is required.";
		   String expectedClassWarning="Please select your class.";
		   String expectedSyllabusWaring="Please select your syllabus.";
		   
		   String expectedParentName="Parent name is required.";
		   String expectedParentNumber="Parent mobile number is required.";
		   
		   Assert.assertEquals(driver.findElement(By.id("error-name")).getText(), expectedFullNameWarning);
		   Assert.assertEquals(driver.findElement(By.id("error-email")).getText(), expectedEmailWarning);
		   Assert.assertEquals(driver.findElement(By.id("error-password")).getText(), expectedPasswordWarning);
		   Assert.assertEquals(driver.findElement(By.id("error-class")).getText(), expectedClassWarning);
		   Assert.assertEquals(driver.findElement(By.id("error-parent_name")).getText(), expectedParentName);
		   Assert.assertEquals(driver.findElement(By.id("error-parent_number")).getText(), expectedParentNumber);
		   Assert.assertEquals(driver.findElement(By.id("error-syllabus")).getText(),expectedSyllabusWaring);
	  }
	  
	  @AfterSuite
	  public void browserQuit() {
		  driver.quit();		  

}
}
