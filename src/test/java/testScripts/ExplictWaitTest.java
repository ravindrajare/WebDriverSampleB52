package testScripts;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class ExplictWaitTest {
  @Test
  public void waitTest() {
	  
	  WebDriver driver=new ChromeDriver();
	  
	  driver.get("https://uitestingplayground.com/ajax");
	  
	  WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
	  
	  
  }
}
