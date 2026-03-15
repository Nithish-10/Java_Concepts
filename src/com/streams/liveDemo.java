package com.streams;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class liveDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver","C:\\Users\\NITHISH\\IdeaProjects\\chromedriver-win64\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		Thread.sleep(3000);
		//click on column 
		
		driver.findElement(By.xpath("//tr//th[1]")).click();
		
		//capture all web elements into list
		
		List<WebElement>  elementsList = driver.findElements(By.xpath("//tr//th[1]"));
		
		//capture text of all web elements into new list
		List<String> orginalList = elementsList.stream().map(s ->s.getText()).collect(Collectors.toList());
		

		//sort in the list of step 3 -> sorted list 
		List<String> sortedList = orginalList.stream().sorted().collect(Collectors.toList());
		
		//compare original list vs sorted list
		Assert.assertTrue(orginalList.equals(sortedList));
		List<String> price;
		//Scan the name column with getText -> Rice-> print the price of the rice
		do {
			List<WebElement>  rows = driver.findElements(By.xpath("//tr//th[1]"));
			price= rows.stream().filter(s->s.getText().contains("Rice")).map(s->getPriceVeggie(s)).collect(Collectors.toList());
			price.forEach(a->System.out.println(a)); //a-> represents every items in the list
			if(price.size()<1)

			{

			driver.findElement(By.cssSelector("[aria-label='Next']")).click();

			}

			}while(price.size()<1);


//			if(price.size()<1)
//			{
//				//driver.findElement(By.cssSelector("[aria-label='Next']")).click();
//				WebElement nextBtn = driver.findElement(By.cssSelector("[aria-label='Next']"));
//				if (nextBtn.isEnabled()) {
//				    nextBtn.click();
//				} else {
//				    break;
//				}
//
//			}
//			}while(price.size()<1);
		
	}

	private static String getPriceVeggie(WebElement s) {
		
		// TODO Auto-generated method stub
		String pricevalue= s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return null;
	}

	

}
