package javaPrograms;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class NewTabTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement newTab=driver.findElement(By.xpath("//div[@id='HTML4']//button"));
		newTab.click();
		Set<String> windowHandle=driver.getWindowHandles();
		Iterator<String>iterator=windowHandle.iterator();
		iterator.next();
		while(iterator.hasNext())
		{
			String childWindow=iterator.next();
			driver.switchTo().window(childWindow);
		}
		System.out.println(driver.getTitle());
//		driver.quit();
	}

}
