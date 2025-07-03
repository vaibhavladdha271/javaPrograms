package javaPrograms;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileDownloadTest {

	public static void main(String[] args) throws Exception {
		String downloadPath = "C:\\Users\\vaibh\\Downloads";

		HashMap<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("download.default_directory", downloadPath);
		chromePrefs.put("download.prompt_for_download", false);
		chromePrefs.put("safebrowsing.enabled", true);
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		options.setExperimentalOption("prefs", chromePrefs);
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		String fileName="info.txt";
		String pdfFileName="info.pdf";
		boolean isDownloaded=false;
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		WebElement downloadFileLink=driver.findElement(By.xpath("//a[text()='Download Files']"));
		downloadFileLink.click();
		wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("div.date-outer"))));
		WebElement textField=driver.findElement(By.id("inputText"));
		textField.sendKeys("My name is Vaibhav");
		driver.findElement(By.id("generateTxt")).click();
		driver.findElement(By.id("txtDownloadLink")).click();
		for (int i = 0; i < 10; i++) {  // max 10 seconds wait
		    if (isFileDownloaded(downloadPath, fileName)) {
		        isDownloaded = true;
		        break;
		    }
		    Thread.sleep(1000); // wait 1 second before retry
		}

		System.out.println("File downloaded: " + isDownloaded);
		driver.findElement(By.id("generatePdf")).click();
		driver.findElement(By.id("pdfDownloadLink")).click();
		for (int i = 0; i < 10; i++) {  // max 10 seconds wait
		    if (isFileDownloaded(downloadPath, pdfFileName)) {
		        isDownloaded = true;
		    }
		    Thread.sleep(1000); // wait 1 second before retry
		}

		System.out.println("File downloaded: " + isDownloaded);
		driver.quit();
	}
	
	public static boolean isFileDownloaded(String downloadDir, String fileName) {
	    File dir = new File(downloadDir);
	    File[] dirContents = dir.listFiles();

	    for (File file : dirContents) {
	        if (file.getName().equals(fileName)) {
	            return true;
	        }
	    }
	    return false;
	}

}
