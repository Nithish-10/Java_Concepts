package com.example.selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_7_WebTables_Assignment {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;  //It typecasts the WebDriver instance (driver) into a JavascriptExecutor object.
		
		js.executeScript("window.scrollBy(0,900)");
		Thread.sleep(3000);
	
		
		js.executeScript("document.querySelector('.table-display').scrollTop=5000");
		
		List<WebElement>values =  driver.findElements(By.cssSelector(".table-display td:nth-child(3)"));
		int sum=0;
		for (int i=0;i<values.size();i++)
		{
			//System.out.println(Integer.parseInt(values.get(i).getText()));
			
			sum=sum+Integer.parseInt(values.get(i).getText());
			
		}
		System.out.println("Total : "+sum);
		
		driver.findElement(By.cssSelector(".totalAmount")).getText();
		
		WebElement table=driver.findElement(By.id("product"));
		System.out.println("Row Count : "+table.findElements(By.tagName("tr")).size());
		System.out.println("Column Count : "+table.findElements(By.tagName("tr")).get(0).findElements(By.tagName("th")).size());
		
		List<WebElement> secondrow=table.findElements(By.tagName("tr")).get(2).findElements(By.tagName("td"));
		
		System.out.println(secondrow.get(0).getText()+"||"+secondrow.get(1).getText()+"||"+secondrow.get(2).getText());
//		System.out.println(secondrow.get(0).getText());
//		System.out.println(secondrow.get(1).getText());
//		System.out.println(secondrow.get(2).getText());

		
	}

}
