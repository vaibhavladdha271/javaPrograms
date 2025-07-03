package javaPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProgressBarTest {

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
		driver.get("https://demoqa.com/progress-bar");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement progressBar=driver.findElement(By.xpath("//div[@class='progress']/div"));
		WebElement startButton=driver.findElement(By.id("startStopButton"));
		js.executeScript("arguments[0].click();", startButton);
		while(true)
		{
			if(progressBar.getText().equals("50%"))
			{
				System.out.println("Progress Completed");
				js.executeScript("arguments[0].click();", startButton);
				break;
			}
		}
		//startButton.click();
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.domAttributeToBe(progressBar, "aria-valuenow", "100"));
		driver.quit();
	}
}
