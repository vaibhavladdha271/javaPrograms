package javaPrograms;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class SliderTest {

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
		// Open MakeMyTrip
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		WebElement slider=driver.findElement(By.id("slider-range"));
		WebElement handle1 = driver.findElements(By.xpath("//span[contains(@class,'ui-slider-handle')]")).get(0); // left handle
        WebElement handle2 = driver.findElements(By.xpath("//span[contains(@class,'ui-slider-handle')]")).get(1); // right handle
        int sliderWidth = slider.getSize().width;
        System.out.println("Slider width = " + sliderWidth);
        Actions actions = new Actions(driver);
        // Example: Move left handle to 150 (starting 75)
        int minTarget = 100; 
        int min = 0, max = 500;
        int initialValue1 = 75; // starting position for handle1
        double pixelsPerUnit = (double)sliderWidth / (max - min); // Pixels per value
        int move1=(int)((minTarget-initialValue1)*pixelsPerUnit);
        actions.clickAndHold(handle1).moveByOffset(move1, 0).build().perform();
        System.out.println(pixelsPerUnit);
        int maxTarget=450;
        int initialValue2=300;
        int move2=(int)((maxTarget-initialValue2)*pixelsPerUnit);
        actions.clickAndHold(handle2).moveByOffset(move2, 0).build().perform();
        WebElement sliderRangeValue=driver.findElement(By.id("amount"));
        int maxRetries=10;
        int retryCount=0;
        while(retryCount<maxRetries)
        {
        	String amountText=sliderRangeValue.getDomProperty("value");
        	String[] parts=sliderRangeValue.getDomProperty("value").replace("$","").split("-");
        	int minSliderValue=Integer.parseInt(parts[0].trim());
        	int maxSliderValue=Integer.parseInt(parts[1].trim());
        	if(minSliderValue!=minTarget)
        	{
        		int direction=(minTarget>minSliderValue)?+1:-1;
        		actions.clickAndHold(handle1).moveByOffset(direction, 0).release().perform();
        	}
        	if(maxSliderValue!=maxTarget)
        	{
        		int direction=(maxTarget>maxSliderValue)? +1: -1;
        		actions.clickAndHold(handle2).moveByOffset(direction,0).release().perform();
        	}
        	if((minSliderValue==minTarget)&&(maxSliderValue==maxTarget))
        	{
        		System.out.println("Slider is properly adjusted");
        		System.out.println(amountText);
        	}
        	retryCount++;
        }
        if (retryCount == maxRetries) {
            System.out.println("Warning: Slider correction did not fully converge within retry limit.");
        }

        Thread.sleep(5000);
        System.out.println(move1);
        System.out.println(move2);
        System.out.println(sliderRangeValue.getDomProperty("value"));
        driver.quit();
	}

}
