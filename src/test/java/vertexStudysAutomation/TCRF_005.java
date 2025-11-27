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

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class TCRF_005 {
	
	WebDriver driver;
	
	  @BeforeSuite
	  public void beforeSuite() {
	    
	  driver = new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	 		
	  }
	  
	  @BeforeMethod
	  public void beforeMethod() {
		  driver.get("https://study.vertexstudys.com/");
	  }
	  
	  @Test
	  public void verifyRegisterEntiringFromLandingPage() {
		  
		  driver.findElement(By.xpath("//a[@href='pages/register.php']")).click();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		  
		  String URL=driver.getCurrentUrl();
		  String expectedFirstHeading= "Create your account";
		  String expectedSecondHeading="Register below to get started";
		  
		  Assert.assertEquals(expectedFirstHeading,driver.findElement(By.xpath("//p[text()='Create your account']")).getText() );
		  Assert.assertEquals(expectedSecondHeading,driver.findElement(By.xpath("//p[text()='Register below to get started']")).getText());
		  System.out.println(URL);
		  
		  
	  }
	  
	  @Test
	  public void verifyRegisterEntiringFromLoginPage() {
		  
		  driver.findElement(By.xpath("//a[@href='pages/login.php']")).click();
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		  
		  driver.findElement(By.xpath("//a[@href='register.php']")).click();
		  
		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		  
		  String URL=driver.getCurrentUrl();
		  String expectedFirstHeading= "Create your account";
		  String expectedSecondHeading="Register below to get started";
		  
		  Assert.assertEquals(expectedFirstHeading,driver.findElement(By.xpath("//p[text()='Create your account']")).getText() );
		  Assert.assertEquals(expectedSecondHeading,driver.findElement(By.xpath("//p[text()='Register below to get started']")).getText());
		  System.out.println(URL);
		  
		  
	  }
	  
	  @AfterSuite
	  public void browserQuit() {
		  driver.quit();
	  }
}
