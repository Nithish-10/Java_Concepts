package com.example.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

public class Assignment_2_UI_Dropdowns_EditBoxes_ErrorValdiation_Assignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		
		System.out.println("/******Name**********/");
		driver.findElement(By.name("name")).sendKeys("Mothilal");
		System.out.println(driver.findElement(By.name("name")).getAttribute("value"));
		
		System.out.println("/******Email ID**********/");
		driver.findElement(By.name("email")).sendKeys("mothilal456@gmail.com");
		System.out.println(driver.findElement(By.name("email")).getAttribute("value"));
		
		System.out.println("/******PASSWORD**********/");
		driver.findElement(By.xpath("//input[@id='exampleInputPassword1']")).sendKeys("mothilal@456");
		
		System.out.println("/******Check Box**********/");
		boolean ischecked;
		ischecked = driver.findElement(By.id("exampleCheck1")).isSelected();
		System.out.println("Is checkbox selected? " + ischecked);
		Assert.assertFalse(ischecked);
		
		driver.findElement(By.id("exampleCheck1")).click();
		ischecked = driver.findElement(By.id("exampleCheck1")).isSelected();
		System.out.println("Is checkbox selected? " + ischecked);
		Assert.assertTrue(ischecked);
		
		System.out.println("/******Drop Down**********/");
	
		driver.findElement(By.id("exampleFormControlSelect1")).click();
		driver.findElement(By.xpath("//select[@id='exampleFormControlSelect1']/option[1]")).click();
		String selected = driver.findElement(By.id("exampleFormControlSelect1")).getAttribute("value");
		System.out.println("Selected option value: " + selected);
		
		System.out.println("/******Radio Button**********/");
		System.out.println(driver.findElement(By.id("inlineRadio1")).isSelected());
		driver.findElement(By.id("inlineRadio1")).click();
		System.out.println(driver.findElement(By.id("inlineRadio1")).isSelected());
		
		System.out.println("/******Calender**********/");
		
		driver.findElement(By.name("bday")).sendKeys("05/01/2025");
		
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		
		driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible'] ")).getText();
		System.out.println(driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible'] ")).getText());
	}

}
