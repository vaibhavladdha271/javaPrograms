package javaPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class shadowDOMTest {
	
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Actions action=new Actions(driver);
		JavascriptExecutor js=(JavascriptExecutor)driver;
//		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
//		WebElement nameIcon=driver.findElement(By.xpath("//*[local-name()='svg'][@iconid=\"editon\"]"));
//		action.moveToElement(nameIcon).click(nameIcon).build().perform();
//		WebElement nameField=driver.findElement(By.className("nameFld"));
//		nameField.sendKeys("Vaibhav");
		WebElement shadowHost=driver.findElement(By.cssSelector("a.learningHub"));
//		SearchContext shadowRoot=shadowHost.getShadowRoot();
		WebElement shadowRoot=(WebElement)js.executeScript("return arguments[0].shadowRoot", shadowHost);
		WebElement nameTextField=shadowRoot.findElement(By.id("kils"));
		nameTextField.sendKeys("Vaibhav");
//		driver.quit();
	}
}
