package javaPrograms;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

public class AlertTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		FirefoxDriver driver = new FirefoxDriver();
		driver.get(null);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement popupWindowButton=driver.findElement(By.id("PopUp"));
		popupWindowButton.click();
		Set<String> windows=driver.getWindowHandles();
		Iterator<String>iterator=windows.iterator();
		String parentWindow=iterator.next();
		while(iterator.hasNext())
		{
			driver.switchTo().window(iterator.next());
			System.out.println(driver.getTitle());
		}
		driver.quit();
	}

}
