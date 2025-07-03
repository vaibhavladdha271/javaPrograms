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

public class ShadowDOMTests {
	
	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Actions action=new Actions(driver);
		JavascriptExecutor js=(JavascriptExecutor)driver;
		WebElement shadowHost=driver.findElement(By.id("shadow_host"));
		SearchContext shadowRoot=shadowHost.getShadowRoot();
		WebElement mobileText=shadowRoot.findElement(By.cssSelector("span#shadow_content span"));
		System.out.println(mobileText.getText());
		WebElement nestedShadowHost=shadowRoot.findElement(By.cssSelector("div#nested_shadow_host"));
		SearchContext nestedShadowRoot=nestedShadowHost.getShadowRoot();
		WebElement laptopText=nestedShadowRoot.findElement(By.cssSelector("div#nested_shadow_content div"));
		System.out.println(laptopText.getText());
		WebElement blogLink=nestedShadowRoot.findElement(By.cssSelector("a[href='https://www.pavantestingtools.com/']"));
		blogLink.click();
		driver.quit();
	}
}
