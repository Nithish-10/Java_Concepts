package com.selenium.demopack;

public class PrymidTriangle3Multiple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("/*****---Example-1---*****/");
		int l=1;
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=1*i;j++) {
				System.out.print(l*3+" ");
				l++;
			}
			System.out.println(" ");
		}
		System.out.println("/*****---Example-2--ANOTHER FORMAT---*****/");
		int m = 1;
		for(int i = 1; i <= 4; i++) 
		{
		    for(int j = 1; j <= i; j++) 
		    {
		        System.out.print(m * 3 + " ");
		        m++;
		    }
		    System.out.println(); 
		}

	}

}
