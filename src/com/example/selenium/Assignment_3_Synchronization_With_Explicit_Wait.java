package com.example.selenium;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment_3_Synchronization_With_Explicit_Wait {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //Implicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); //Explicit wait
		
		
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("learning");

		driver.findElement(By.xpath("//label[contains(@class, 'customradio')]/span[text()=' User']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
		driver.findElement(By.id("okayBtn")).click();
		driver.findElement(By.xpath("//div[@class='form-group']/select[@class='form-control']")).click();
		
		
//		WebElement staticDropDown = driver.findElement(By.xpath("//div[@class='form-group']/select[@class='form-control']"));		
//		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//select[@class='form-control']/option[text()='Consultant']")));
//		driver.findElement(By.xpath("//select[@class='form-control']/option[text()='Consultant']")).click();
//		Select dropdown =new Select(staticDropDown);
//		dropdown.selectByVisibleText("Consultant");
		
		WebElement staticDropDown = driver.findElement(By.xpath("//div[@class='form-group']/select[@class='form-control']"));
		wait.until(ExpectedConditions.visibilityOf(staticDropDown));
		Select dropdown = new Select(staticDropDown);
		dropdown.selectByVisibleText("Consultant");
		System.out.println("Selected option: " + dropdown.getFirstSelectedOption().getText()); // Optionally verify selection
		
		driver.findElement(By.xpath("//span/input[@id='terms']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("signInBtn")));
		driver.findElement(By.id("signInBtn")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.partialLinkText("Checkout")));

		List <WebElement> products = driver.findElements(By.cssSelector(".card-footer .btn-info"));
		for(int i =0;i<products.size();i++)
		{
			products.get(i).click();
		}
		driver.findElement(By.partialLinkText("Checkout")).click();
	}
}
