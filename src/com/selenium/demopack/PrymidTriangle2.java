package com.selenium.demopack;

public class PrymidTriangle2 {

	public static void main(String[] args) {
		// TODO Auto-generated method 
		
		System.out.println("/*****---Example-1---*****/");
		int k=1;
		for(int i=0;i<4;i++)
		{
			for(int j=1;j<=1+i;j++)
			{
				System.out.print(k+" ");
				k++;
			}
			System.out.println(" ");
		}
		
		System.out.println("/*****---Example-2---*****/");
		
		for(int i=0;i<4;i++)
		{
			for(int j=1;j<=1+i;j++) {
				System.out.print(j+" ");
			}
			System.out.println(" ");
		}
		

	}

}

/*
1  
2 3  
4 5 6  
7 8 9 10  
*/

//Step-by-step Execution:
//The outer loop (for(i=0; i<4; i++)) controls the number of rows.
//The inner loop (for( j=1; j<=1+i; j++)) determines how many numbers to print in each row.
//The variable k starts at 1 and increments after each number is printed.
//Loop Execution Breakdown:
//Iteration 1 (i = 0):
//Inner loop runs 1 + 0 = 1 time.
//Prints: 1
//k is incremented to 2.
//Iteration 2 (i = 1):
//Inner loop runs 1 + 1 = 2 times.
//Prints: 2 3
//k is incremented to 4.
//Iteration 3 (i = 2):
//Inner loop runs 1 + 2 = 3 times.
//Prints: 4 5 6
//k is incremented to 7.
//Iteration 4 (i = 3):
//Inner loop runs 1 + 3 = 4 times.
//Prints: 7 8 9 10
//k is incremented to 11.


