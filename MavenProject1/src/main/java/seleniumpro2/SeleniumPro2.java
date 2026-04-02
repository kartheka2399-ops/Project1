package seleniumpro2;
import java.util.List;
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumPro2 {

	public static void main(String[] args) throws InterruptedException {
		
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://practice-automation.com/");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Form Fields"))).click();
		
		//WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.findElement(By.name("name-input")).sendKeys("aswin");
		//driver.findElement(By.xpath("//input[@type='password']")).sendKeys("12345");
		
		//css//
		driver.findElement(By.cssSelector("input[type='password']")).sendKeys("12345");
		
		Thread.sleep(5000);
		
		int count=0;
		List<WebElement> checkboxes=driver.findElements(By.cssSelector("input[type='checkbox']"));
		for(WebElement cb:checkboxes) {
			
			if(!cb.getAttribute("id").equals("drink3")){
				cb.click();
				count++;
			}
		}
		System.out.println(count);
		
		/*int count =0;
		for(WebElement cb: checkboxes) {
			if(!cb.getAttribute("id").equals("drink3")&&cb.isSelected()){
			
			count++;
		}
		}
		System.out.println(count);*/
		
		//driver.findElement(By.id("drink1")).click();
		
		
		
		/*WebElement coffee=driver.findElement(By.id("drink3"));
		if(!coffee.isSelected()) {
			coffee.click();
		}*/
		
		String title=driver.getTitle();
		System.out.println(title);
		
		driver.findElement(By.id("color1")).click();
		
		/*WebElement dropdown=driver.findElement(By.id("automation"));
		Select select=new Select(dropdown);
		select.selectByVisibleText("Yes");*/
		
		
		Thread.sleep(5000);
		List<WebElement> dropdown=driver.findElements(By.id("automation"));
		
		for(WebElement dd:dropdown) {
			if(dd.getText().equals("Yes")) {
				dd.click();
			}
			
			driver.navigate().back();
			
			JavascriptExecutor je=((JavascriptExecutor)driver);
			je.executeScript("window.scrollBy(0,800)", "");
			
		}
		
		
		
		
		//driver.findElement(By.id("submit-btn")).click();
		
		//css
		driver.findElement(By.cssSelector("#submit-btn")).click();
		
		Thread.sleep(3000);
		WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(10));
		
		Alert alert=wait.until(ExpectedConditions.alertIsPresent());
		System.out.println(alert.getText());
		Thread.sleep(4000);
		alert.accept();
		
		List<WebElement> inputs=driver.findElements(By.tagName("input"));
		System.out.println(inputs.size());
		for(WebElement element:inputs) {
			System.out.println(element.getAttribute("id"));
		}
		
		
	}		
	
	

}
