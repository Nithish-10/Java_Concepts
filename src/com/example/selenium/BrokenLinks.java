package com.example.selenium;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		
		//Broken URL
		//Step-1 Is to get all urls tied up with links using selenium
		//Java methods will call url's and gets you the status code
		//if status code >400 then the url is not working -> link which tied to url is broken
		//"a[herf*=\"soapui\"]" - css selector
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		//String url = driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href");
	    //System.out.println("Checking link: " + url);
	     
	     List<WebElement> links = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
	     SoftAssert a= new SoftAssert(); //lets you check many conditions in one test and report all failures together, instead of stopping at the first failure.
	     //Normal (Hard) Assert (Assert.assertEquals, Assert.assertTrue, etc.) → If the assertion fails, the test method stops immediately and does not execute further lines.
	     //SoftAssert →It collects all assertion results during the test without stopping execution immediately.At the end, you call a.assertAll() to report all failures together.
	     
	     for(WebElement link: links)
	     {
	    	 String url= link.getAttribute("href");
	    
			 HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
			 conn.setRequestMethod("HEAD");  
		     conn.connect();
		     int respCode= conn.getResponseCode();
		     System.out.println(respCode);
//		     if(respCode>400)
//		     {
//		    	 System.out.println("The link with Text"+ link.getText()+"is broken with code" + respCode);
//		    	 Assert.assertTrue(false);
//		     }
		     
		     a.assertTrue(respCode<400,"The link with Text"+ link.getText()+"is broken with code" + respCode);
	     }
	     a.assertAll();
	}

}
