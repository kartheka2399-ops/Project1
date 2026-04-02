package seleniumlocators;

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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
public class SeleniumLocators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://demo.automationtesting.in");
		driver.findElement(By.xpath("//button[@id=\"btn2\"]")).click();
		
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Register"))).click();

		driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys("aswin");
		driver.findElement(By.cssSelector("input[placeholder='Last Name']")).sendKeys("Kumar");
		
//----------------------------------------------------------------------------------------------------------------------------
		
//radio button
		
		WebElement radio=driver.findElement(By.xpath("//input[@value='Male']"));
		radio.click();
		System.out.println(radio.isSelected());
//------------------------------------------------------------------------------------------------------------------//		
//Scrolling
		JavascriptExecutor je=(JavascriptExecutor)driver;
		je.executeScript("window.scrollBy(0,500);");
		
//-------------------------------------------------------------------------------------------------------------------		
//checkboxes		
		
		List<WebElement> checkboxes=driver.findElements(By.cssSelector("input[type='checkbox']"));
		
		for(WebElement check:checkboxes) {
			String value=check.getAttribute("value");
			if(value.equals("Cricket")||value.equals("Movies")){
				if(!check.isSelected())
				//wait.until(ExpectedConditions.elementToBeClickable(check)).click();
					check.click();
			}
		}
//----------------------------------------------------------------------------------------------------------------		
//dropdown
		
		Select dropdown=new Select(driver.findElement(By.id("Skills")));
		dropdown.selectByVisibleText("XML");
		
		List<WebElement> options=driver.findElements(By.id("Skills"));
		for(WebElement opt:options) {
			
			System.out.println(opt.getText());
			
			
		}
//-------------------------------------------------------------------------------------------------------------------------		
	//custom dropdown without selectclass
	
	/*WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(10));	
	WebElement countries=wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@type='search']")));
	countries.click();
	countries.sendKeys("Ind");
	
	WebElement indiaOption=wait1.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text[],'India')]")));
	indiaOption.click();		*/
		
//dob dropdown
		Select year=new Select(driver.findElement(By.xpath("//select[@placeholder='Year']")));
		year.selectByValue("1997");
		Select month=new Select(driver.findElement(By.xpath("//select[@placeholder='Month']")));
		month.selectByValue("September");
		Select day=new Select(driver.findElement(By.xpath("//select[@placeholder='Day']")));
		day.selectByValue("23");
//--------------------------------------------------------------------------------------------------------------------------
//navigate to alert section
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,-800);");
		
		driver.findElement(By.xpath("//a[contains(text(),'SwitchTo')]")).click();
		
//switch to alert->alert is a string
	driver.findElement(By.linkText("Alerts")).click();
	driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
	Alert ok= driver.switchTo().alert();
	String text=ok.getText();
	System.out.println(text);
	ok.accept();
	
	
	
//window Handling->is a string
	
	driver.findElement(By.xpath("//a[contains(text(),'SwitchTo')]")).click();
	
	driver.findElement(By.xpath("//a[contains(text(),'Windows')]")).click();
	
	String parentwindow=driver.getWindowHandle();
	System.out.println(driver.getTitle());
	
	
	driver.findElement(By.xpath("//a[contains(text(),'Open New Seperate Windows')]")).click();
	driver.findElement(By.xpath("//button[@onclick='newwindow()']")).click();//child window click
	Set<String> childwindows=driver.getWindowHandles();
	
	
	for(String window:childwindows) {
		if(!window.equals(parentwindow)) {
			driver.switchTo().window(window);
			System.out.println(driver.getTitle());
			driver.close();
			
		}
	}
	driver.switchTo().window(parentwindow);
	
//-------------------------------------------------------------------------------------------------------------------------)
	
	//framehandling
	
	
	JavascriptExecutor je1=(JavascriptExecutor)driver; 
	je1.executeScript("window.scrollBy(0,-800);");
	driver.findElement(By.xpath("//a[contains(text(),'SwitchTo')]")).click();
	
	WebDriverWait wait1=new WebDriverWait(driver,Duration.ofSeconds(10));
	
	wait1.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//a[contains(text(),'Frames')]")))).click();
	
	//JavascriptExecutor je1=(JavascriptExecutor)driver; 
	//je1.executeScript("window.scrollBy(0,800);");
	driver.switchTo().frame("SingleFrame");
	JavascriptExecutor je3=(JavascriptExecutor)driver; 
	je3.executeScript("window.scrollBy(0,800);");
	driver.findElement(By.xpath("//input[@type='text']")).sendKeys("aswin");
	driver.switchTo().defaultContent();
//nested frames
	driver.findElement(By.xpath("//a[contains(text(),'Iframe with in an Iframe')]")).click();
//outer frame		
	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']")));
//nested inner frame
	driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']")));
		
	driver.switchTo().defaultContent();	
	
	JavascriptExecutor je4=(JavascriptExecutor)driver;
	je.executeScript("window.scrollBy(0,-800);");
	//drag and drop-static
	driver.findElement(By.xpath("//a[contains(text(),'Interactions')]")).click();
	
	//List<WebElement> dragoptions=
	driver.findElement(By.xpath("//a[contains(text(), 'Drag and Drop')]")).click();
	
	/*for(WebElement dropoptions:dragoptions) {
		if(dragoptions.equals("Static")) {
			dropoptions.click();
		}
	}*/
	driver.findElement(By.xpath("//a[contains(text(),'Static')]")).click();
	je4.executeScript("window.scrollBy(0,500);");
	
	WebElement source=driver.findElement(By.id("angular"));
	WebElement target=driver.findElement(By.id("droparea"));
	
	Actions action=new Actions(driver);
	action.dragAndDrop(source, target).build().perform();
	
	je4.executeScript("window.scrollBy(0,-500);" );
	
	driver.findElement(By.xpath("//a[contains(text(),'Interactions')]")).click();
	
	//List<WebElement> dragoptions=
	driver.findElement(By.xpath("//a[contains(text(), 'Drag and Drop')]")).click();
	driver.findElement(By.xpath("//a[contains(text(),'Dynamic')]")).click();
	je4.executeScript("window.scrollBy(0,500);" );
	
	WebElement source1=driver.findElement(By.id("node"));
	WebElement target1=driver.findElement(By.id("droparea"));
	
	Actions action1=new Actions(driver);
	action1.dragAndDrop(source1, target1).build().perform();
	
	

		}
		
		
	}


