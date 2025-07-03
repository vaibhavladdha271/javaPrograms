package javaPrograms;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class DateCalendarHandling {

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
		WebElement datePicker1=driver.findElement(By.id("datepicker"));
		datePicker1.click();
		String monthValue=driver.findElement(By.xpath("//div[@class='ui-datepicker-title']/span[1]")).getText();
		String yearValue=driver.findElement(By.xpath("//div[@class='ui-datepicker-title']/span[2]")).getText();
//		WebElement nextButton=driver.findElement(By.cssSelector("a.ui-datepicker-next"));
		while(true)
		{
			if(monthValue.equalsIgnoreCase("June"))
			{
				break;
			}
			else {
			driver.findElement(By.cssSelector("a.ui-datepicker-next")).click();
			}
			monthValue=driver.findElement(By.xpath("//div[@class='ui-datepicker-title']/span[1]")).getText();
		}
		List<WebElement> rowsList=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
		rowsList.stream().filter(a->a.getText().equals("20")).findFirst().ifPresent(WebElement::click);
		WebElement datePicker2=driver.findElement(By.id("txtDate"));
		datePicker2.click();
		WebElement monthDropdown=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select selectMonth=new Select(monthDropdown);
		selectMonth.selectByVisibleText("Jul");
		WebElement yearDropdown=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select selectYear=new Select(yearDropdown);
		selectYear.selectByVisibleText("2015");
		List<WebElement> dateList2=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
		dateList2.stream().filter(a->a.getText().equals("20")).findFirst().ifPresent(WebElement::click);
		WebElement startDate=driver.findElement(By.id("start-date"));
//		startDate.click();
		startDate.sendKeys("2025-07-01");
		WebElement endDate=driver.findElement(By.id("end-date"));
//		endDate.click();
		endDate.sendKeys("2025-08-01");
		WebElement submitBtn=driver.findElement(By.cssSelector("button.submit-btn"));
		submitBtn.click();
		WebElement dateRangeText=driver.findElement(By.cssSelector("div#result"));
		System.out.println(dateRangeText.getText());
//		System.out.println(datePicker1.getText());
//		driver.quit();
	}

}
