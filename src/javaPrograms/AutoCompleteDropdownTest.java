package javaPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AutoCompleteDropdownTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
//		options.addArguments("--disable-notifications"); // Disable browser notifications
//		options.addArguments("--disable-extensions");
//		options.addArguments("--disable-popup-blocking");
//		options.addArguments("--disable-infobars");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		// Open MakeMyTrip
		driver.get("https://demoqa.com/auto-complete");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement firstDropdown=driver.findElement(By.xpath("//input[@id='autoCompleteMultipleInput']"));
		firstDropdown.sendKeys("Re");
		List<WebElement> colorList=driver.findElements(By.xpath("//div[contains(@class,'auto-complete__menu-list')]/div"));
		colorList.stream().filter(a->a.getText().equalsIgnoreCase("Green")).findFirst().ifPresent(WebElement::click);
//		driver.quit();
	}

}
