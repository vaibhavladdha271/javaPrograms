package javaPrograms;

import java.io.File;
import java.text.DecimalFormat;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebTableTest {

	public static void main(String[] args) throws Exception {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--start-maximized"); // Opens browser in maximized mode
//		// options.addArguments("--headless=new");
//		// Launch Chrome browser
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://demoqa.com/webtables");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(5));
		List<User> users=getExcelData("UserTestData");
		users.forEach(user->{
			driver.findElement(By.id("addNewRecordButton")).click();
			WebElement modalPopup=wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div[@class='modal-content']"))));
			driver.findElement(By.id("firstName")).sendKeys(user.getFirstName());
			driver.findElement(By.id("lastName")).sendKeys(user.getLastName());
			driver.findElement(By.id("userEmail")).sendKeys(user.getEmail());
			driver.findElement(By.id("age")).sendKeys(String.valueOf(user.getAge()));
			driver.findElement(By.id("salary")).sendKeys(String.valueOf(user.getSalary()));
			driver.findElement(By.id("department")).sendKeys(user.getDepartment());
			driver.findElement(By.id("submit")).click();
		});
		List<WebElement> firstNameList=driver.findElements(By.xpath("//div[@class='rt-table']/div[@class='rt-tbody']/div/div/div[1]"));
		firstNameList.stream().filter(firstName->firstName.getText().equalsIgnoreCase("Vaibhav")).findFirst().ifPresent(firstName->{firstName.getText();System.out.println("All records are inserted");});
		
		driver.quit();
	}
	public static List<User> getExcelData(String fileName) throws Exception
	{
		File file=new File("C:\\Users\\vaibh\\Documents\\"+fileName+".xlsx");
		XSSFWorkbook xssfWorkbook=new XSSFWorkbook(file);
		XSSFSheet sheet=xssfWorkbook.getSheet("UserData");
		return StreamSupport.stream(sheet.spliterator(), false)
				.skip(1)
				.map(row->{
					String firstName=row.getCell(0).getStringCellValue();
					String lastName=row.getCell(1).getStringCellValue();
					String email=row.getCell(2).getStringCellValue();
					int age=(int)row.getCell(3).getNumericCellValue();
					int salary=(int)row.getCell(4).getNumericCellValue();
					String department=row.getCell(5).getStringCellValue();
					return new User(firstName,lastName,email,age,salary,department);
				}).collect(Collectors.toList());
	}
	}
