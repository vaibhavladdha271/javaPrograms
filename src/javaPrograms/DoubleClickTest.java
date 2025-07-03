package javaPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement doubleclickButton=driver.findElement(By.xpath("//button[text()='Copy Text']"));
		Actions action=new Actions(driver);
		action.moveToElement(doubleclickButton).doubleClick(doubleclickButton).build().perform();
		System.out.println(driver.findElement(By.xpath("//input[@id='field2']")).getAttribute("value"));
		driver.quit();
	}

}
