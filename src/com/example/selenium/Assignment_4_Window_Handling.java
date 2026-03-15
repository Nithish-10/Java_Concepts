package com.example.selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_4_Window_Handling {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/");
		Thread.sleep(1000);
		//window_1
		driver.findElement(By.cssSelector("a[href='/windows']")).click();
		Thread.sleep(1000);
		//window_2
		driver.findElement(By.cssSelector("a[href='/windows/new']")).click();
		Set<String> windows= driver.getWindowHandles();  //[parentID, childID, subchildID]
		Iterator <String> it=windows.iterator();
		String parentID = it.next();
		String childID = it.next();
		
		driver.switchTo().window(childID);
		driver.findElement(By.cssSelector("div[class='example'] h3")).getText();
		//System.out.println(driver.findElement(By.xpath("//h3[normalize-space()='New Window']")).getText());
		System.out.println(driver.findElement(By.cssSelector("div[class='example'] h3")).getText());
		Thread.sleep(1000);
		driver.switchTo().window(parentID);
		driver.findElement(By.cssSelector("div[class='example'] h3")).getText();
		System.out.println(driver.findElement(By.cssSelector("div[class='example'] h3")).getText());
		
		
	}

}
