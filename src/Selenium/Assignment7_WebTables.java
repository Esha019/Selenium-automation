package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment7_WebTables {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("Webdriver.chrome.driver", "/Users/eshad/Downloads/chromedriver-win64/chromedriver-win64");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(5000);
		
		//Size of rows in web table
		List<WebElement> rows = driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr[td]"));
		System.out.print(rows.size());
		
		//Size of columns in web table
		List<WebElement> columns = driver.findElements(By.xpath("//table[@class='table-display']/tbody/tr/th"));
		System.out.print(columns.size());
		
		//Print content of 2nd row from the table
		List<WebElement> row2 = driver.findElements(By.xpath("table[@class='table-display']/tbody/tr[td][2]"));
		System.out.print(row2.size());
	}
}
