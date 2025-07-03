package javaPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WindowsTableTest {

	public static void main(String[] args) throws Exception {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.navigate().refresh();
		JavascriptExecutor js=(JavascriptExecutor)driver;
		for(int i=0;i<7;i++)
		{
		js.executeScript("window.scrollBy(0, 300);");
		Thread.sleep(1000);
		}
		WebElement selectDropdown=wait.until(
	            ExpectedConditions.presenceOfElementLocated(By.id("dt-length-0"))
		        );
		js.executeScript("arguments[0].scrollIntoView(true);", selectDropdown);
		Select select=new Select(selectDropdown);
		System.out.println(select.getAllSelectedOptions().get(1).getText());
		driver.quit();
		}
}
