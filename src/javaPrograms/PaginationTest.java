package javaPrograms;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class PaginationTest {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		// options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> paginationLinks = driver.findElements(By.xpath("//ul[@id='pagination']/li/a"));
		List<WebElement> products;
//		List<WebElement> productNames=driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[2]"));
//		List<WebElement> productPrices=driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[3]"));
//		Iterator<WebElement> productPriceIterator=productPrices.iterator();
		Iterator<WebElement> paginationIterator = paginationLinks.iterator();
		for (WebElement pagination : paginationLinks) {
			pagination.click();
			for (int i = 0; i < paginationLinks.size(); i++) {
				products = driver
						.findElements(By.xpath("//table[@id='productTable']/tbody/tr[" + i + "]/td["+i+1+"]"));
				
				for (WebElement product : products) {
					System.out.print(product.getText());
					System.out.println();
				}
			}
		}
//		for (WebElement pagination : paginationLinks) {
//			pagination.click();
//			List<WebElement> productID = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[1]"));
//			List<WebElement> productNames = driver.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[2]"));
//			List<WebElement> productPrices = driver
//					.findElements(By.xpath("//table[@id='productTable']/tbody/tr/td[3]"));
//			Iterator<WebElement> productPriceIterator = productPrices.iterator();
//			productNames.stream().map(name -> Map.entry(name.getText(), productPriceIterator.next().getText())).forEach(
//					entry -> System.out.println("Product: " + entry.getKey() + "|" + "Price: " + entry.getValue()));
//
//		}
//		productNames.stream().filter(product->product.getText().equalsIgnoreCase("SmartWatch")).map(productPrices.stream().forEach()
//		forEach(product->System.out.println(product.getText()));
//		productPrices.stream().forEach(price->System.out.println(price.getText()));
		driver.quit();
	}

}
