package com.example.selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment_5_Frames {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("a[href='/nested_frames']")).click();
		
		// Switch to frame-top first
		driver.switchTo().frame("frame-top");

        // Then switch to the middle frame inside frame-top
        driver.switchTo().frame("frame-middle");

        // Now you are inside frame-middle
        String middleText = driver.findElement(By.id("content")).getText();
        System.out.println("Text in middle frame: " + middleText);

        // Switch back to main page (default content)
        driver.switchTo().defaultContent();
		
		
	}

}
