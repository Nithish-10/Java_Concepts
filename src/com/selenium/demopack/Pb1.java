package com.selenium.demopack;

public class Pb1 {
	public static void main(String[] args) {
		
		//Nested Loop
		
		for(int i=1;i<=4;i++) //(outer loop)this loop will work 4 times
		{
			System.out.println("*outer loop started*");
			for(int j=1;j<=4;j++) //(inner loop)
			{
				System.out.println("inner loop");
			}
			System.out.println("*outer loop end*");
		}
	}
}
