package javaPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HiddenElementTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		WebElement hiddenElementLink=driver.findElement(By.xpath("//a[text()='Hidden Elements & AJAX']"));
		hiddenElementLink.click();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("div#container"))));
		WebElement inputBox1=driver.findElement(By.id("input1"));
		inputBox1.sendKeys("Test");
		WebElement toggleButton=driver.findElement(By.id("toggleInput"));
		toggleButton.click();
		WebElement statusLabel=driver.findElement(By.id("statusLabel"));
		System.out.println(statusLabel.getText());
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.id("input2"))));
		WebElement inputBox2=driver.findElement(By.id("input2"));
		inputBox2.sendKeys("Test2");
		driver.findElement(By.id("checkbox1")).click();
		driver.findElement(By.id("toggleCheckbox")).click();
		System.out.println(statusLabel.getText());
		driver.findElement(By.id("checkbox2")).click();
		driver.findElement(By.id("loadContent")).click();
		WebElement ajaxContent=driver.findElement(By.id("//div[@id='ajaxContent']/p"));
		wait.until(ExpectedConditions.visibilityOf(ajaxContent));
		System.out.println(ajaxContent.getText());
//		driver.quit();
	}

}
