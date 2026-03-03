package ParallerlScript;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.opencsv.CSVReader;
import com.opencsv.exceptions.CsvValidationException;

public class LogInTest {

    WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Test(dataProvider = "loginData")
    public void loginTest(String strUser, String strPwd) {
    	WebElement uName = driver.findElement(By.id(readObjPath("userName")));
        uName.sendKeys(strUser);

        WebElement pwd = driver.findElement(By.id(readObjPath("password")));
        pwd.sendKeys(strPwd);

        WebElement btnLogin = driver.findElement(By.id(readObjPath("loginBtn")));
        btnLogin.click();

        WebElement header = driver.findElement(By.cssSelector(readObjPath("headerMsg")));
        Assert.assertTrue(header.isDisplayed(), "Login failed!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @DataProvider(name = "loginData")
    public Object[][] getData() throws CsvValidationException, IOException {
        String path = System.getProperty("user.dir")
                + "//src//test//resources//testData//loginData.csv";

        CSVReader reader = new CSVReader(new FileReader(path));
        String[] cols;
        ArrayList<Object[]> dataList = new ArrayList<>();

        // Skip header row if present
        reader.readNext();

        while ((cols = reader.readNext()) != null) {
            Object[] record = {cols[0], cols[1]};
            dataList.add(record);
        }
        reader.close();

        return dataList.toArray(new Object[dataList.size()][]);
    }

    public String readObjPath(String objName) {
        String objPath = "";
        String path = System.getProperty("user.dir")
                + "\\src\\test\\resources\\testData\\loginRepo.xlsx";

        try (FileInputStream fin = new FileInputStream(path);
             XSSFWorkbook workbook = new XSSFWorkbook(fin)) {

            XSSFSheet loginSheet = workbook.getSheet("Sheet1");

            for (int i = 1; i <= loginSheet.getLastRowNum(); i++) {
                XSSFRow row = loginSheet.getRow(i);
                if (row != null && row.getCell(0).getStringCellValue().equalsIgnoreCase(objName)) {
                    objPath = row.getCell(1).getStringCellValue();
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (objPath.isEmpty()) {
            throw new RuntimeException("Object path not found for: " + objName);
        }

        return objPath;
    }
}
