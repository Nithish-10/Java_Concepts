package com.example.selenium;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class SelIntrodution {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//Invoking the browser
		//Chrome - ChromeDriver -> Methods
		//ChromeDriver driver= new ChromeDriver();
		
		
		
		//Steps to invoke the chromedriver//
		//Selenium Manager
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com");
		/*it helps to get the title of the website*/
		String title=driver.getTitle();
		System.out.println(title);
		/*it helps to get the current URL of the launching website page*/
		System.out.println(driver.getCurrentUrl());
		Thread.sleep(15);
		/*it helps to close the driver*/
		//driver.close();/*it helps to close the particular tab or window page alone*/
		driver.quit();/*it helps to close all assiociated windows opened by selenium*/
		
		
		

	}

}
