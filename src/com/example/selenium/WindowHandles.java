package com.example.selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowHandles {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/loginpagePractise/#");
		Thread.sleep(1000);
		
		driver.findElement(By.cssSelector(".blinkingText")).click();
		
		//It helps to get you the window Handle ID's
		Set<String> windows= driver.getWindowHandles();  //[parentID, childID, subchildID]
		Iterator <String> it=windows.iterator();
		String parentID = it.next();
		String childID = it.next();
		
		driver.switchTo().window(childID);
		//System.out.println(driver.findElement(By.cssSelector("p[class='im-para red'] strong")).getText());
		System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
		//driver.findElement(By.cssSelector("p[class='im-para red'] strong")).getText();
		driver.findElement(By.cssSelector(".im-para.red")).getText();
		String emailID = driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
		System.out.println(emailID);
		
		driver.switchTo().window(parentID);
		driver.findElement(By.id("username")).sendKeys(emailID);
		
		
		}

}
