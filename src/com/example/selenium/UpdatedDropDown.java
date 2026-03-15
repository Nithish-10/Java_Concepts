package com.example.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


/*
 * TestNG is the one of the testing framework
 * Assertion : Assertions in Selenium are used to validate test results by comparing actual outcomes (from the web application) with expected results. 
 * They help ensure your test behaves as expected. Assertions are commonly used with testing frameworks like:
 * 		TestNG (org.testng.Assert)
 * 		JUnit (org.junit.Assert)
 */

public class UpdatedDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		/*****************************************************************************/
		System.out.println("/********CHECK BOX CONCEPTS**********/");
		Thread.sleep(1000);
		driver.findElement(By.name("ctl00$mainContent$chk_friendsandfamily")).click();
		Thread.sleep(1000);
		
		Assert.assertFalse(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
//		Assert.assertFalse(false);
//		
//		System.out.println(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
		Thread.sleep(1000);
		System.out.println(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		Thread.sleep(1000);
		Assert.assertTrue(driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).isSelected());
		Assert.assertTrue(true);
		
		System.out.println("/********Count the Number of check boxex**********/");
		/* // Count the number of check boxes available//
		 * Step 1: to find out the common locator for all the elements for which you want.
		 * step 2: 
		 */
		
		driver.findElements(By.cssSelector("input[type='checkbox']")).size(); // size represent the count of the check boxes.
		System.out.println(driver.findElements(By.cssSelector("input[type='checkbox']")).size()+" Check boxes you have in this page.");
		/******************************************************************************/
		System.out.println("/********Radio Button concepts**********/");
		
		//System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());
		
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		
		//System.out.println(driver.findElement(By.name("ctl00$mainContent$view_date2")).isEnabled());
		System.out.println(driver.findElement(By.id("Div1")).getDomAttribute("style"));
		if(driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1"))
		{
			System.out.println("its enabled");
			Assert.assertTrue(true);
		}
		else
		{
			Assert.assertTrue(false);
		}
		
		/******************************************************************************/
		System.out.println("/********PASSENGERS count concepts**********/");
		
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(1000);
		//driver.findElement(By.id("hrefIncAdt")).click();
		
		/**************While Loop************/
		/*int i=1;
		while(i<5)
		{
			driver.findElement(By.id("hrefIncAdt")).click(); //4 times
			i++;
		}*/
		
		/**************For Loop************/
		for(int i=1;i<5;i++)
		{
			Thread.sleep(1000);
			driver.findElement(By.id("hrefIncAdt")).click(); //4 times
		    
		}
		driver.findElement(By.id("btnclosepaxoption")).click();
		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult");
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
	}

}
