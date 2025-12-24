package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Practise {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		//Practise Amazon example
		driver.get("https://www.amazon.in/ref=nav_logo");
		
		WebElement accList = driver.findElement(By.xpath("//span[contains(text(),\"Account & Lists\")]"));
		
		Actions actions = new Actions(driver);
		
		actions.moveToElement(accList).perform();
		
//		driver.findElement(By.xpath("//span[contains(text(),\"Account & Lists\")]"))();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()=\"Your Account\"]")).click();
		
		//Practise Rahul Shetty example
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		driver.findElement(By.xpath("//input[@type='checkbox'][1]")).click();
		
		boolean checkSel = driver.findElement(By.xpath("//input[@type='checkbox'][1]")).isSelected();
		
		System.out.println(checkSel);
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@type='checkbox'][1]")).click();
		
		boolean uncheckSel = driver.findElement(By.xpath("//input[@type='checkbox'][1]")).isSelected();
		
		System.out.println(uncheckSel);
		
		int checkboxSize = driver.findElements(By.xpath("//input[@type='checkbox']")).size();
		System.out.println(checkboxSize);
		
		
	}

}
