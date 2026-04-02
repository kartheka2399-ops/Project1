package testnghandson;

import java.util.List;
import java.util.Set;
import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

@Listeners(listerners.l1.class)
public class TestngHandson {

	//public static void main(String[] args) {
		// TODO Auto-generated method stub
	@Test
	public void hard() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.mycontactform.com/");
		
		//AssertEquals
		WebElement help=driver.findElement(By.linkText("Help"));
		Assert.assertTrue(help.isDisplayed());
		driver.close();

}
	@Test
	public void soft() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		SoftAssert sa = new SoftAssert();
		sa.assertEquals(driver.getTitle(),"hi");
		
		driver.close();
		sa.assertAll();//actual result of soft assert
		
		
	}
}

