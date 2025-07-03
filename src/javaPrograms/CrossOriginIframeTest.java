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

public class CrossOriginIframeTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver=null;
//		= new ChromeDriver(options);
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		WebElement googleFormIframe=driver.findElement(By.xpath("//iframe[contains(@id,'google')]"));
		wait.until(ExpectedConditions.visibilityOf(googleFormIframe));
		driver.switchTo().frame(googleFormIframe);
		WebElement radioBtn=driver.findElement(By.xpath("(//div[@role='radio'])[1]"));
		radioBtn.click();
		WebElement submitBtn=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(),'Submit')]")));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitBtn);
        submitBtn.click();
	}

}
