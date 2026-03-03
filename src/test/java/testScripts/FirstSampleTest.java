package testScripts;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstSampleTest {
  @Test
  public void loginTest() {
	  
	  //Disable The "SavePassword" pop up
	  Map<String,Object> prefs=new HashMap<String, Object>();
	  prefs.put("Credentials_enable_service", false);
	  prefs.put("Profile_password_manager_enable", false);
	  
	  ////disable the change password  pop related to databreach
	  prefs.put("profile.password_manager_leak_detection", false);
	  
	  //create the ChromeOption object
	  
	  ChromeOptions options=new ChromeOptions();
	  options.setExperimentalOption("prefs",prefs);
	  
	  WebDriver driver=new ChromeDriver(options);
//	  driver.manage().window().maximize();
	  driver.get("https://the-internet.herokuapp.com/login");
	  
	  driver.navigate().to("https://the-internet.herokuapp.com/login");
	  WebElement inpUser=driver.findElement(By.id("username"));
	  inpUser.sendKeys("tomsmith");
	  driver.findElement(By.name("password")).sendKeys("SuperSecretPassword!");
	 // driver.findElement(By.className("radius")).click();
	  driver.findElement(By.tagName("button")).click();
	  
	  driver.navigate().back();
	  System.out.println("Title ..."+driver.getTitle());
	  Assert.assertEquals(driver.getTitle(), "The Internet");
	  
	  driver.navigate().forward();
	  
	// driver.findElement(By.linkText("Element Selenium")).click();
	  
  //	  driver.findElement(By.partialLinkText("selenium")).click();
	  
	
	 
	 
	  
  }
}
