package javaPrograms;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import org.openqa.selenium.*;

public class MakemyTripDate {

	public static void main(String[] args) throws Exception {

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
		options.addArguments("--disable-notifications"); // Disable browser notifications
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-infobars");

		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);

		// Open MakeMyTrip
		driver.get("https://demoqa.com/date-picker");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebElement dateElement = driver.findElement(By.id("datePickerMonthYearInput"));
		dateElement.click();
		WebElement monthPicker = driver.findElement(By.className("react-datepicker__month-select"));
		Select monthSelect = new Select(monthPicker);
		monthSelect.selectByValue("11");
		WebElement yearPicker = driver.findElement(By.className("react-datepicker__year-select"));
		Select yearSelect = new Select(yearPicker);
		yearSelect.selectByValue("1989");
		List<WebElement> dateList = driver.findElements(By.cssSelector("div.react-datepicker__day"));
		dateList.stream().filter(date -> date.getText().equalsIgnoreCase("12")).findFirst()
				.ifPresent(WebElement::click);
		WebElement dateTimeElement = driver.findElement(By.id("dateAndTimePickerInput"));
		js.executeScript("arguments[0].click();", dateTimeElement);
		Actions action = new Actions(driver);
//        action.moveToElement(dateTimeElement).click(dateTimeElement).build().perform();
		WebElement monthDropdown = driver
				.findElement(By.xpath("//div[contains(@class,'react-datepicker__month-dropdown-container')]"));
		action.moveToElement(monthDropdown).click(monthDropdown).build().perform();
//        js.executeScript("arguments[0].click();", monthDropdown);
		List<WebElement> monthList = driver
				.findElements(By.xpath("//div[@class='react-datepicker__month-dropdown']/div"));
//        monthList.stream().map(month->month.getText()).forEach(System.out::println);
		monthList.stream().filter(month -> month.getText().equalsIgnoreCase("December")).findFirst()
				.ifPresent(WebElement::click);
		WebElement yearDropdown = driver
				.findElement(By.xpath("//div[contains(@class,'react-datepicker__year-dropdown-container')]"));
//        js.executeScript("arguments[0].click();", yearDropdown);
		action.moveToElement(yearDropdown).click(yearDropdown).build().perform();
		WebElement downArrow = driver.findElement(By.cssSelector("a.react-datepicker__navigation--years-previous"));
		while (true) {
			List<WebElement> yearList = driver
					.findElements(By.xpath("//div[@class='react-datepicker__year-dropdown']/div"));
			Optional<WebElement> match = yearList.stream().filter(year -> year.getText().equalsIgnoreCase("1989"))
					.findFirst();
			if (match.isPresent()) {
				match.get().click();
				break;
			}
			downArrow.click();
			new WebDriverWait(driver, Duration.ofSeconds(5)).until(ExpectedConditions
					.presenceOfAllElementsLocatedBy(By.xpath("//div[@class='react-datepicker__year-dropdown']/div")));

		}
		List<WebElement> daysList=driver.findElements(By.xpath("//div[@class='react-datepicker__week']/div"));
		daysList.stream().filter(day->day.getText().equalsIgnoreCase("20")).findFirst().ifPresent(WebElement::click);
//		WebElement monthAndYear = driver.findElement(By.cssSelector("div.react-datepicker__current-month"));
		System.out.println("Date time Value: " + dateTimeElement.getDomAttribute("value"));
		driver.quit();

	}

}
