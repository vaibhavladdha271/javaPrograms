package javaPrograms;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrokenLinks {

	public static void main(String[] args) throws Exception {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		options.addArguments("--disable-notifications"); // Disable browser notifications
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-infobars");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		String site = "http://www.amazon.in";
		// Open MakeMyTrip
		driver.get(site);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		List<String> urlList = new ArrayList<String>();
		long startTime=System.currentTimeMillis();
		for (WebElement link : links) {
			String url = link.getDomAttribute("href");
			urlList.add(site+url);
			checkBrokenLink(site+url);

		}
		
		long endTime=System.currentTimeMillis();
		System.out.println("Time taken:"+(endTime-startTime));
		driver.quit();
	}

	public static void checkBrokenLink(String url)
	{
		int noOfBrokenLinks=0;
		URL httpUrl = null;
		HttpURLConnection httpConnection;
		try {
			httpUrl = new URL(url);
			httpConnection = (HttpURLConnection)httpUrl.openConnection();
			httpConnection.connect();
			if(httpConnection.getResponseCode()>=400)
			{
				System.out.println("Broken links:"+url);
				noOfBrokenLinks++;
			}
			else
			{
				System.out.println("Not a broken link:"+url);
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}			
	}
}