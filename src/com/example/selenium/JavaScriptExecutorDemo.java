package com.example.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutorDemo {

	public static void main(String[] args) throws InterruptedException {

		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;  //It typecasts the WebDriver instance (driver) into a JavascriptExecutor object.
		
		js.executeScript("window.scrollBy(0,900)");
		Thread.sleep(3000);
	
		
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000");
		
		List<WebElement>values =  driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
		int sum=0;
		for (int i=0;i<values.size();i++)
		{
			//System.out.println(Integer.parseInt(values.get(i).getText()));
			
			sum=sum+Integer.parseInt(values.get(i).getText());
			
		}
		System.out.println(sum);
		
		driver.findElement(By.cssSelector(".totalAmount")).getText();

	}

}
