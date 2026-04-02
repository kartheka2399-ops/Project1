
package seleniumpro1;

import java.time.Duration;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import io.github.bonigarcia.wdm.WebDriverManager;


public class SeleniumPro1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

			//System.setProperty("webdriver.chrome.driver","E:\\ECLIPSE\\drivers\\chromedriver-win32\\chromedriver.exe");
			//ChromeDriver driver=new ChromeDriver();
			WebDriverManager.chromedriver().setup();
			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://letcode.in/");
			
			
			driver.findElement(By.linkText("Work-Space")).click();
			WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
			WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Edit")));
			element.click();
			
			
			driver.findElement(By.id("fullName")).sendKeys("ABCD");
			driver.findElement(By.id("join")).sendKeys("Person", Keys.TAB);
			String Value=driver.findElement(By.id("getMe")).getAttribute("value");
			System.out.println(Value);
			driver.findElement(By.id("clearMe")).clear();
			Boolean confirm=driver.findElement(By.id("noEdit")).isEnabled();
			System.out.println(confirm);
			String ReadOnly=driver.findElement(By.id("dontwrite")).getAttribute("readonly");
			System.out.println(ReadOnly);
			driver.navigate().back();
			
		
}
	
}	
