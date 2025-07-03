package javaPrograms;

import java.awt.Desktop.Action;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class LinksTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Actions action=new Actions(driver);
		List<WebElement> linksList=driver.findElements(By.xpath("//div[@id='laptops']/a"));
		linksList.stream().forEach(links->{action.keyDown(Keys.CONTROL)
			.click(links).keyUp(Keys.CONTROL)
			.build().perform();});
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> iterator=windows.iterator();
		String parentWindow=iterator.next();
		while(iterator.hasNext())
		{
			driver.switchTo().window(iterator.next());
			System.out.println(driver.getTitle());
		}
		driver.quit();
	}

}
