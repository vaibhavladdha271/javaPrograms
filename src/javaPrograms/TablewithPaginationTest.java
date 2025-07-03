package javaPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.*;

public class TablewithPaginationTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		String entries="25";
		WebElement entriesDropdown=driver.findElement(By.id("dt-length-0"));
//		wait.until(null)
		Select select=new Select(entriesDropdown);
		select.selectByValue(entries);
		WebElement entriesText=driver.findElement(By.xpath("//div[@class='dt-info']"));
		System.out.println(entriesText.getText());
		driver.quit();
	}

}
