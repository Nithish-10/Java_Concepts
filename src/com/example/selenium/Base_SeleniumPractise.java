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
import org.openqa.selenium.support.ui.WebDriverWait;

public class Base_SeleniumPractise {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS); //Implicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); //Explicit wait
		
		String[] itemsNeeded = { "Brocolli", "Cucumber", "Potato", "Water Melon" };
		int count = 0;
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		Thread.sleep(2000);
		addItems( driver, count, itemsNeeded);
		
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		//driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click();
		driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		
		driver.findElement(By.xpath("//button[@class='promoBtn']")).click();
		
		//EXPLICIT WAIT
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
		
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		
		
	}

	public static void addItems(WebDriver driver, int count, String[] itemsNeeded) throws InterruptedException 
	{
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		Thread.sleep(2000);
		for (int i = 0; i < products.size(); i++) {
			String[] productName = products.get(i).getText().split("-");
			String productNames = productName[0].trim();
			// check whether name you extracted is present in array or not.
			// convert array into array list for easy search.
			//
			List itemsNeededList = Arrays.asList(itemsNeeded);
			Thread.sleep(2000);

			if (itemsNeededList.contains(productNames)) {
				count++;
				driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click();
				Thread.sleep(2000);
				if (count == itemsNeeded.length) {
					break;
				}
			}
		}
		// driver.close();
	}

}
