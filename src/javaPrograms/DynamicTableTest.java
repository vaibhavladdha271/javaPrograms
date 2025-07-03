package javaPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicTableTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		options.addArguments("--disable-notifications"); // Disable browser notifications
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-infobars");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		String site="https://practice.expandtesting.com/dynamic-table";
		// Open MakeMyTrip
		driver.get(site);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> rows=driver.findElements(By.xpath("//table[contains(@class,'table-striped')]/tbody/tr"));
		for(int i=1;i<=rows.size();i++)
		{
			WebElement browser=driver.findElement(By.xpath("//table[contains(@class,'table-striped')]/tbody/tr["+i+"]//td[1]"));
			if(browser.getText().equalsIgnoreCase("Chrome"))
			{
				System.out.println("CPU Load:"+driver.findElement(By.xpath("//td[normalize-space()='Chrome']/following-sibling::*[contains(text(),'%')]")).getText());
			}
		}
		wait.until((ExpectedConditions.alertIsPresent()));
		driver.quit();
	}

}
