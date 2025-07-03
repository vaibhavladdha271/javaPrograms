package javaPrograms;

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

public class SearchResultsTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Actions action=new Actions(driver);
		driver.findElement(By.id("Wikipedia1_wikipedia-search-input")).sendKeys("United States");
		driver.findElement(By.className("wikipedia-search-button")).click();
//		List<WebElement> linksList=driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']/div/a"));
//		linksList.stream().forEach(link->action.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).build().perform());
		WebElement moreLink=driver.findElement(By.xpath("//div[@id='Wikipedia1_wikipedia-search-more']/a"));
		moreLink.click();
		Set<String> windows=driver.getWindowHandles();
		Iterator<String> iterator=windows.iterator();
		String parentWindow=iterator.next();
		String childWindow=iterator.next();
		driver.switchTo().window(childWindow);
//		System.out.println(driver.getTitle());
		List<WebElement> linksList=driver.findElements(By.xpath("//div[@class='mw-search-result-heading']/a"));
		linksList.stream().forEach(link->{System.out.println(link.getDomAttribute("title"));});
//		while(iterator.hasNext())
//		{
//			driver.switchTo().window(iterator.next());
//			System.out.println(driver.getTitle());
//		}
		driver.quit();
	}

}
