package pack2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Class2 {
	
@Test(groups="one")
public void m1() {
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.google.com");
	WebDriverWait w=new WebDriverWait(driver,Duration.ofSeconds(5));
	w.until(ExpectedConditions.titleIs("Google"));
	w.until(ExpectedConditions.elementToBeClickable(By.linkText("Images"))).click();
	driver.close();
	
	
	
	
}
	

}
