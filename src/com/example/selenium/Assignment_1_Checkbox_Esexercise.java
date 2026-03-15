package com.example.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Assignment_1_Checkbox_Esexercise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		System.out.println("/********CHECK BOX CONCEPTS**********/");
		Thread.sleep(1000);
		
		Assert.assertFalse(driver.findElement(By.cssSelector("input[id='checkBoxOption1']")).isSelected());
//		driver.findElement(By.cssSelector("input[id='checkBoxOption1']")).isSelected();
//		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[id='checkBoxOption1']")).click();
		WebElement checkbox= driver.findElement(By.cssSelector("input[id='checkBoxOption1']"));
		Thread.sleep(1000);
//		System.out.println(driver.findElement(By.cssSelector("input[id='checkBoxOption1")).isSelected());
//		Thread.sleep(1000);
		Assert.assertTrue(driver.findElement(By.cssSelector("input[id='checkBoxOption1")).isSelected());
		Assert.assertTrue(true);
		Thread.sleep(3000);
		
		
		if(checkbox.isSelected())
		{
			checkbox.click();
		}
		Thread.sleep(3000);
		Assert.assertFalse(driver.findElement(By.cssSelector("input[id='checkBoxOption1")).isSelected());
		Assert.assertFalse(false);
		System.out.println("/********CHECK BOX CONCEPTS -- count**********/");
		//input[type='checkbox']
		driver.findElements(By.cssSelector("input[type='checkbox']")).size(); // size represent the count of the check boxes.
		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size()+" Check boxes you have in this page.");
		
	}

}
