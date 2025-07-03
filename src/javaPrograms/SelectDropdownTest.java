package javaPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class SelectDropdownTest {
	
	public static void main(String[] args) throws Exception {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		options.addArguments("--disable-notifications"); // Disable browser notifications
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-infobars");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		// Open MakeMyTrip
		driver.get("https://demoqa.com/select-menu");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions action=new Actions(driver);
		WebElement groupDropdown=driver.findElement(By.xpath("//div[@id='withOptGroup']/div"));
//		action.moveToElement(groupDropdown).click(groupDropdown).build().perform();
		js.executeScript("arguments[0].click();", groupDropdown);
		List<WebElement> dropdownList=driver.findElements(By.xpath("//div[contains(@class,'css-11unzgr')]/div"));
		dropdownList.stream().map(a->a.getText()).forEach(System.out::println);
		//driver.quit();
	}
	
}
