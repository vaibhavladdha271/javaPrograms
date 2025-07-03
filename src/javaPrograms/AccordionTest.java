package javaPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class AccordionTest {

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
		driver.get("https://demoqa.com/accordian");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Actions action=new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement accordion1=driver.findElement(By.id("section1Heading"));
		System.out.println(accordion1.getText());
//		accordion1.click();
		WebElement accordion1Text=driver.findElement(By.xpath("//div[@id='section1Content']/p"));
		System.out.println(accordion1Text.getText());
		WebElement accordion2=driver.findElement(By.id("section2Heading"));
		System.out.println(accordion2.getText());
		js.executeScript("arguments[0].click();", accordion2);
//		action.moveToElement(accordion2).click(accordion2).build().perform();
//		accordion2.click();
		List<WebElement> accordion2Text=driver.findElements(By.xpath("//div[@id='section2Content']/p"));
		accordion2Text.stream().map(a->a.getText()).forEach(System.out::println);
//		driver.quit();
	}

}
