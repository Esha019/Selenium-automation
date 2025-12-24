package Selenium;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AddToCartPractise {

	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "/Users/eshad/Downloads/chromedriver-win64/chromedriver-win64");
		WebDriver driver = new ChromeDriver();
		String[] itemsNeeded = {"Cucumber", "Brocolli", "Beetroot"};
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/");
		
		addItems(driver, itemsNeeded);
	}
	
	public static void addItems(WebDriver driver, String[] itemsNeeded) {
		int j =0;
	List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
	
	for(int i=0; i<products.size(); i++) {
		String[] name = products.get(i).getText().split("-");
		String formattedName = name[0].trim();
		
		//format it to get actual vegetable name

		//convert array into array list for easy search

		//check whether name you extracted is present in arrayList or not-
		List<String> itemNeededList = Arrays.asList(itemsNeeded);
		if(itemNeededList.contains(formattedName))
		{ 
			j++;
			//click on Add to cart
			driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
		}
		
		if(j==itemsNeeded.length)
		{
			break;
		}
	}
	}

}
