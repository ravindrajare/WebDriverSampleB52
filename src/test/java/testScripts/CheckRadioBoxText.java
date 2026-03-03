package testScripts;

import java.nio.channels.Selector;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;



public class CheckRadioBoxText {

  WebDriver driver;
  @BeforeMethod
  public void beforeMethod()
  {
       driver=new ChromeDriver();
	  
	  
	  driver.manage().window().maximize();
	  driver.get("https://testautomationpractice.blogspot.com");
  }
  @Test
  
  public void CheckRadio() {
	   
	 
	  WebElement gender=driver.findElement(By.id("female"));
	  
	  if(!gender.isSelected())
	  {
		  gender.click();
	  }
	  
	  
	  
	  
	 // driver.navigate().to("https://the-internet.herokuapp.com/login");
  }
  @Test
  public void CheckRadio1() {
	   
	  
	  
	 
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
}
