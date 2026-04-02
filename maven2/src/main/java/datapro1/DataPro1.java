package datapro1;


import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DataPro1 {

ChromeDriver driver;
    
    // Data provider - helps with data driven test cases that cary same method but
    //                  run multiple times with different data sets 

    @DataProvider(name = "dhivya")
    public static Object[][] DataSet(){
        // arrayname[row][col]
        Object[][] obj = {
                {"Dhivyakarthi123", "12345"},//row   00   01  02
                {"DDD", "555"},             //row   10   11  12
                {"DEEPA","3456"}
                };
        return obj;
    }

    @Test(dataProvider = "dhivya")// we made the cnnection     
    //first    type=valid   username=Dhivyakarthi123   password=12345
    //second   type=invalid username=DDD               password=555
    //third    type=in      username=DEEPA             password=3456
    public void DataProvSampleTest(String username, String password) throws InterruptedException {
    	//System.setProperty("webdriver.chrome.driver", "E:\\e\\chromedriver.exe");
		//driver= new ChromeDriver();
    	

		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));

        driver.get("https://www.mycontactform.com/");

        
        // login (used for both valid and invalid case)
        driver.findElement(By.id("user")).sendKeys(username);
        driver.findElement(By.id("pass")).sendKeys(password);
       driver.findElement(By.name("btnSubmit")).click();
       

       
        Thread.sleep(2000);
        driver.quit();
    }

}
