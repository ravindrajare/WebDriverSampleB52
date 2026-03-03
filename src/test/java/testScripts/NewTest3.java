package testScripts;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class NewTest3 {
  @Test
  public void displayTest() {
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
	  
	  
	  driver.manage().window().maximize();
	  driver.get("https://automationbookstore.dev");
	  
	  driver.findElement(By.id("searchBar")).sendKeys("test");
	  WebElement closeIcon=driver.findElement(By.cssSelector("a[title='Clear text']"));
	  
	  System.out.println(closeIcon.isDisplayed());
	  
	  if(closeIcon.isDisplayed())
	  {
		  closeIcon.isDisplayed();
	  }
	  
	  
  }
}
