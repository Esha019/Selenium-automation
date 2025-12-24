package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelIntroduction {

	public static void main(String[] args) {
		System.setProperty("Webdriver.chrome.driver", "/Users/eshad/Downloads/chromedriver-win64/chromedriver-win64");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com");

		System.out.println(driver.getTitle());

		System.out.println(driver.getCurrentUrl());

		driver.close();
		//driver.quit();

	}

}
