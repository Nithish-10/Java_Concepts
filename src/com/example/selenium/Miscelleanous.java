package com.example.selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.TakesScreenshot;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Miscelleanous {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize(); //It helps to maximize the window
		driver.manage().deleteAllCookies(); //It helps to delete all the cookies in your browser
		//driver.manage().deleteCookieNamed("sessionKey"); //It helps to delete only one cookie in browser
		//driver.manage().
		
		driver.get("https://google.com/");
		
		//How to take screenshot using selenium 
		
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File("C:\\Users\\NITHISH\\Desktop\\Selenium\\selenium_screenshots\\google.png"));
		
	}

}
