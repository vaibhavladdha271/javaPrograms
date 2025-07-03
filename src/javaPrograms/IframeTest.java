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

public class IframeTest {

	public static void main(String[] args) throws Exception {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://selectorshub.com/iframe-scenario/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		Actions action=new Actions(driver);
//		WebElement iframeLink=driver.findElement(By.xpath("//a[contains(text(),'Click here to practice iframe and nested iframe sc')]"));
//		action.moveToElement(iframeLink).click(iframeLink).build().perform();
//		Set<String> windows=driver.getWindowHandles();
//		Iterator<String> iterator=windows.iterator();
//		String parentWindow=iterator.next();
//		String childWindow=iterator.next();
//		driver.switchTo().window(childWindow);
		WebElement frame1=driver.findElement(By.xpath("//iframe[@id='pact1']"));
		driver.switchTo().frame(frame1);
		WebElement inputField=driver.findElement(By.id("inp_val"));
		inputField.sendKeys("Test");
		WebElement frame2=driver.findElement(By.xpath("//iframe[@id='pact2']"));
		driver.switchTo().frame(frame2);
		WebElement inputField2=driver.findElement(By.id("jex"));
		inputField2.sendKeys("test1");
		WebElement inputField3=driver.findElement(By.id("glaf"));
		inputField3.sendKeys("Test2");
		driver.quit();
	}

}
