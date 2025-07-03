package javaPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SortTableValues {

	public static void main(String[] args) throws Exception {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		for(int i=0;i<8;i++)
		{
			js.executeScript("window.scrollBy(0,300);");
			Thread.sleep(1000);
		}
		List<WebElement> countryList=driver.findElements(By.xpath("//table[@id='tablepress-1']/tbody/tr/td[5]"));
		wait.until(ExpectedConditions.visibilityOfAllElements(countryList));
		WebElement nextButton=driver.findElement(By.cssSelector("button.next"));
		wait.until(ExpectedConditions.visibilityOf(nextButton));
		nextButton.click();
		for(WebElement countryValue:countryList)
		{
			nextButton.click();
//			if(nextButton.getDomAttribute("aria-disabled").equals(true))
//				break;
			System.out.println(countryValue.getText());
			countryList=driver.findElements(By.xpath("//table[@id='tablepress-1']/tbody/tr/td[5]"));
		}

	}

}
