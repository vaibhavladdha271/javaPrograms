package javaPrograms;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UploadfileTest {

	public static void main(String[] args) throws Exception {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		options.addArguments("--disable-notifications"); // Disable browser notifications
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-infobars");
		//options.addArguments("--headless=new");
		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		List<String> fileList=new ArrayList<>();
		fileList.add("C:\\Users\\vaibh\\Downloads\\1000303494.jpg");
		fileList.add("C:\\Users\\vaibh\\Downloads\\Vaibhav_Laddha_Associated_QA_Lead.pdf");
		String combinedPaths = fileList.stream().collect(Collectors.joining("\n"));
		WebElement singleFileUpload=driver.findElement(By.id("singleFileInput"));
		singleFileUpload.sendKeys("C:\\Users\\vaibh\\Downloads\\1000303494.jpg");
		driver.findElement(By.xpath("//form[@id='singleFileForm']/button")).click();
		String singleFileStatus=driver.findElement(By.id("singleFileStatus")).getText();
		List<String> fileContents=Arrays.asList(singleFileStatus.split(","));
		fileContents.stream().forEach(System.out::println);
//		WebElement multipleFileUpload=driver.findElement(By.id("multipleFilesInput"));
//		multipleFileUpload.sendKeys(combinedPaths);
//		driver.findElement(By.xpath("//form[@id='multipleFilesForm']/button")).click();
//		WebElement multipleFileStatus=driver.findElement(By.xpath("//p[@id='multipleFilesStatus']"));
////		wait.until(ExpectedConditions.textToBePresentInElement(multipleFileStatus, "Multiple files selected:\r\n"
//				+ "1000303494.jpg, Size: 178382 bytes, Type: image/jpeg\r\n"
//				+ "Vaibhav_Laddha_Associated_QA_Lead.pdf, Size: 123481 bytes, Type: application/pdf"));
//		Thread.sleep(500);
//		System.out.println(multipleFileStatus.getText());
		driver.quit();
	}

}
