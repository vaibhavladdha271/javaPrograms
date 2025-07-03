package javaPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class StaticTableTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		options.addArguments("--disable-notifications"); // Disable browser notifications
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-infobars");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		// Open MakeMyTrip
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> tableHeaders=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/th"));
		tableHeaders.stream().forEach(cells->{
			System.out.println(cells.getText());});
		System.out.println("Book names:");
		List<WebElement> bookNames=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/td[1]"));
		bookNames.stream().forEach(books->{
			System.out.println(books.getText());});
		System.out.println("Book Authors:");
		List<WebElement> bookAuthors=driver.findElements(By.xpath("//table[@name='BookTable']/tbody/tr/td[2]"));
		bookAuthors.stream().forEach(Author->{
			System.out.println(Author.getText());});
		driver.quit();
		
	}

}
