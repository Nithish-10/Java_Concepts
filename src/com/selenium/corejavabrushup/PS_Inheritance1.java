package com.selenium.corejavabrushup;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class PS_Inheritance1 {

//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}
	
	@BeforeMethod
	public void Beforerun() {
		System.out.println("I will execute before every test method in parent class");
	}
	
	@Test
	public void doThis() {
		System.out.println("I am doing this in child class");
		
	}
	
	@AfterMethod
	public void Afterrun() {
		System.out.println("I will execute after every test method in parent class");
	}
	

}
