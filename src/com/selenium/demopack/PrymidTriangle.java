package com.selenium.demopack;

public class PrymidTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("/*****---Example-1---*****/");
		int k=1,l=1;
		int rows=4;
		for(int i=1 ;i<=rows;i++)
		{
			for(int j=1;j<=rows-i+1;j++)
			{
				System.out.print(k+" ");
				k++;
			}
			System.out.println( );
		}
		System.out.println("/*****---Example-2---*****/");
		for(int i=0;i<4;i++)
		{
			for(int j=1;j<=4-i;j++)
			{
				System.out.print(l+" ");
				l++;
			}
			System.out.println( );
			
		}
	}

}

/*
1 2 3 4 
5 6 7 
8 9 
10 
 */

//The outer loop runs for 4 rows.
//The inner loop prints decreasing numbers:
//Row 1 → 4 numbers
//Row 2 → 3 numbers
//Row 3 → 2 numbers
//Row 4 → 1 number
//The k value increments to maintain the increasing number sequence.



