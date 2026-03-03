package testScripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class AlerBoxTest {

    @Test(groups = {"phaseone"})
    public void CheckAlertBoxPhaseOne() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Alert Box
        driver.findElement(By.id("alertBtn")).click();
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(alert.getText(), "I am an alert box!");
        alert.accept();

        driver.quit();
    }

    @Test(groups = {"phasetwo"})
    public void CheckAlertBoxPhaseTwo() {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://testautomationpractice.blogspot.com");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Confirm Box
        driver.findElement(By.id("confirmBtn")).click();
        Alert confirm = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(confirm.getText(), "Press a button!");
        confirm.dismiss();

        // Prompt Box
        driver.findElement(By.id("promptBtn")).click();
        Alert prompt = wait.until(ExpectedConditions.alertIsPresent());
        Assert.assertEquals(prompt.getText(), "Please enter your name:");
        prompt.sendKeys("Test User");
        prompt.accept();

        driver.quit();
    }
}
