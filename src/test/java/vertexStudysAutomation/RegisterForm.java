package vertexStudysAutomation;

import java.time.Duration;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class RegisterForm {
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
	   public void formFilling() {
		   driver.findElement(By.id("name")).sendKeys("Devana");
		   driver.findElement(By.id("email")).sendKeys(emailGeneration());
		   driver.findElement(By.id("password")).sendKeys("Devana123456!@");
		   
		   WebElement selectClass=driver.findElement(By.id("class"));
		   Select s = new Select(selectClass);
		   s.selectByValue("10");
		   
		   JavascriptExecutor js = (JavascriptExecutor)driver;
		   js.executeScript("window.scrollBy(0,300)");
		   
		   WebElement selectSyllabus=driver.findElement(By.id("syllabus"));
		   Select a = new Select(selectSyllabus);
		   a.selectByValue("cbse");
		   
		   driver.findElement(By.id("parent_name")).sendKeys("Ananadh");
		   driver.findElement(By.id("parent_number")).sendKeys("9876567897");
		   
		   js.executeScript("window.scrollBy(0,700)");
		   
		   driver.findElement(By.id("personal_number")).sendKeys("9123425425");
		   
		   driver.findElement(By.xpath("//button[@name='register']")).click();
		   	   
		   WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(15));
		   w.until(ExpectedConditions.urlContains("https://study.vertexstudys.com/pages/login"));
		   
		   String firstHeading= driver.findElement(By.xpath("//p[text()='Welcome back!']")).getText();
		   String actualFirstHeading=("Welcome back!");
		   
		   Assert.assertEquals(actualFirstHeading, firstHeading);
	   }
	  
public String emailGeneration() {
	Date date= new Date();
	String datetoString=date.toString();
	String dateNoSpaceAndcoloumn = datetoString.replaceAll("\\s","").replaceAll("\\:","")+ ("@gamil.com");
	
	return dateNoSpaceAndcoloumn;
	}


@AfterSuite
public void quitBrowser() {
	driver.quit();
}

}

