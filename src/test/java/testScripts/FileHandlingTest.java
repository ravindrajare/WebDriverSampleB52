package testScripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.sun.org.apache.bcel.internal.classfile.Utility;

public class FileHandlingTest {

	  WebDriver driver;
	  ExtentReports extentReports;
	  ExtentSparkReporter spark;
	  ExtentTest extentTest;
	  
	  @BeforeMethod
	  public void beforeMethod()
	  {
	       driver=new ChromeDriver();
		  
		  
		  driver.manage().window().maximize();
		  driver.get("https://testautomationpractice.blogspot.com");
	  }
	  
	  @BeforeTest
	  public void setUpExtent()
	  {
		  
		  extentReports =new ExtentReports();
		  spark=new ExtentSparkReporter("test-output/sparkReport.html");
		  extentReports.attachReporter(spark);
	  }
	  
	  @Test
	  
	  public void CheckRadio() {
		   
		  extentTest=extentReports.createTest("Radio buttton Test");
		 
		  WebElement gender=driver.findElement(By.id("female"));
		  
		  if(!gender.isSelected())
		  {
			  gender.click();
		  }
		 
		  Assert.assertTrue(gender.isSelected());
		  
		  
		  
		  
		 // driver.navigate().to("https://the-internet.herokuapp.com/login");
	  }
	  
	  @Test(retryAnalyzer=MyRetry.class)
	 
	  
	  public void CheckRadio1() {
		   
		  
	  extentTest = extentReports.createTest("Checkbox Test");
		 
		  WebElement sunday=driver.findElement(By.id("sunday"));
		  sunday.click();
		  
		  System.out.println("Value of SUnday" + sunday.getDomAttribute("value"));
		  System.out.println("Value of sunday trnslate: " + sunday.getDomAttribute("translate"));
		  
		  if(!sunday.isSelected())
		  {
			  sunday.click();
		  }
		  
		 	  
		 // driver.navigate().to("https://the-internet.herokuapp.com/login");
	  }
	  @Test
	  
	  public void dropDownTest()
	  {
		  
		  
		  Select singSel=new Select(driver.findElement(By.id("country")));
		  singSel.selectByVisibleText("United Kingdom");
		  
		  
	  }
	  @AfterMethod
	  public void tearDown(ITestResult result)
	  {
		  if(
				  result.getStatus()==result.FAILURE) {
			  extentTest.log(Status.FAIL, result.getThrowable().getMessage());
			 // String path=Utility.getScreenShot(driver,"Ravi");
			  
		  }
		  
	  }
	  
	  @AfterTest
	  public void finishExtent()
	  {
		  extentReports.flush();
	  }
	  
	}
