package com.example.selenium;

import java.util.List;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_6_PracticeExercise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		Thread.sleep(1000);
			

		driver.findElement(By.xpath("//*[@id='checkbox-example']/fieldset/label[3]/input")).click();
        String labelText=driver.findElement(By.xpath("//*[@id='checkbox-example']/fieldset/label[3]")).getText();
		System.out.println("Selected Checkbox Label: " + labelText);

		// Dropdown select
		WebElement dropdown = driver.findElement(By.id("dropdown-class-example"));
		Select s = new Select(dropdown);
		s.selectByVisibleText(labelText);

		// Enter label text
		driver.findElement(By.name("enter-name")).sendKeys(labelText);

		// Click alert
		driver.findElement(By.id("alertbtn")).click();
		String text = driver.switchTo().alert().getText();

		if (text.contains(labelText)) {
		    System.out.println("Alert message success");
		} else {
		    System.out.println("Something wrong with execution");
		}
   
	}

}

