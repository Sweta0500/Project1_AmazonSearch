package test;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AmazonTest {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(3000, TimeUnit.MILLISECONDS);
		
		WebElement searchElement = driver.findElement(By.id("twotabsearchtextbox"));
		searchElement.sendKeys("samsung mobile");
		Thread.sleep(5000);
		
		WebElement searchClick = driver.findElement(By.id("nav-search-submit-button"));
		searchClick.click();
		Thread.sleep(5000);
		
		TakesScreenshot tsObj = (TakesScreenshot)driver;
		File fileObj = tsObj.getScreenshotAs(OutputType.FILE);
		File screenshotObj = new File("image.png");
		
		FileUtils.copyFile(fileObj, screenshotObj);
		
		List<WebElement> nameDetails = driver.findElements(By.xpath("//div[@class='a-section']//h2//span"));
		List<WebElement> priceDetails = driver.findElements(By.xpath("//div[@class='a-section']//a//span[@class='a-price-whole']"));
		List<WebElement> priceSymbol = driver.findElements(By.xpath("//div[@class='a-section']//span[@class='a-price-symbol']"));
		
		for( int i=0;i<nameDetails.size();i++)
		{
			System.out.println("The Name of the Products : "+ nameDetails.get(i).getText());
			System.out.println("The Price of the Products : "+ priceSymbol.get(i).getText() +" "+priceDetails.get(i).getText());
		}
		driver.close();
	}

}
