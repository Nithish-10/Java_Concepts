package com.example.selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		
//		Purpose of sendKeys():To enter text into input elements.
//		The purpose of implicit wait is to tell the WebDriver to wait for a certain amount of time when trying to find an element before throwing an error
		driver.findElement(By.id("inputUsername")).sendKeys("Nithish"); //id locater has been used here
		driver.findElement(By.name("inputPassword")).sendKeys("Muruga@12345"); //name locater has been used here
		driver.findElement(By.className("signInBtn")).click(); //className locater has been used here
		
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());		
		
		driver.findElement(By.linkText("Forgot your password?")).click();
		//SYNATX: driver.findElement(By.xpath("//input[@attribute='value']")).sendKeys("Nithish_1001");
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Nithish_1001");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("nithish123@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Name']")).clear();// it helps to clear data in field
		
		//SYNATX: driver.findElement(By.xpath("//input[@attribute='value'][index]")).sendKeys("1236457890");
		driver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("1236457890"); //based on index number i find the x-path
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("nithish456@gmail.com");
		
		//SYNATX: driver.findElement(By.cssSelector("input[attribute='value']:nth-child(index)")).sendKeys("Nithish_1001");
		driver.findElement(By.cssSelector("input[type='text']:nth-child(2)")).sendKeys("Nithish_1001");
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@type='text'][3]")).clear();
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("0987456321");
		
		driver.findElement(By.className("reset-pwd-btn")).click();
		
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());
		Thread.sleep(10000);
		//driver.findElement(By.className("go-to-login-btn")).click();
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		Thread.sleep(10000);
		
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("rahul");
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy");
		Thread.sleep(10000);
		driver.findElement(By.id("chkboxOne")).click();
		Thread.sleep(20000);
		driver.findElement(By.id("chkboxTwo")).click();
		Thread.sleep(10000);
		//driver.findElement(By.xpath("//input[@class='submit signInBtn']")).click();
		driver.findElement(By.xpath("//button[contains(@class,'signInBtn')]")).click();

	}

}
