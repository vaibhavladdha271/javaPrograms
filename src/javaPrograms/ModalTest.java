package javaPrograms;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ModalTest {

	public static void main(String[] args) throws Exception {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://selectorshub.com/xpath-practice-page/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Actions action=new Actions(driver);
		WebElement openModalBtn=wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("myBtn")));
		action.moveToElement(openModalBtn).click(openModalBtn).build().perform();
		Thread.sleep(500);
		WebElement selectorsHubLink=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='modal-header']/h2/a")));
		action.moveToElement(selectorsHubLink).click(selectorsHubLink).build().perform();
		WebElement testcaseStudioLink=driver.findElement(By.xpath("//div[@class='modal-footer']/h3/a"));
		action.moveToElement(testcaseStudioLink).click(testcaseStudioLink).build().perform();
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
