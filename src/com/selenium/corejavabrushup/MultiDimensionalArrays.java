package com.selenium.corejavabrushup;

import java.util.Scanner;

public class MultiDimensionalArrays {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// TODO Auto-generated method stub
		System.out.println("/*****---Example-1---*****/");
		int a[][]=new int[2][3];
		a[0][0]=2;
		a[0][1]=4;
		a[0][2]=6;
		a[1][0]=12;
		a[1][1]=14;
		a[1][2]=16;
		
		System.out.println(a[1][1]);
		
		System.out.println("/*****---Example-2---*****/");
		int arr[][]=new int[2][2];
		for(int i=0;i<2;i++)
		{
			for(int j=0;j<2;j++)
			{
				System.out.print(a[i][j]+" ");
				
			}
			System.out.println(" ");
		}
		
		System.out.println("/*****---Example-3---*****/");
		
		System.out.println("Enter the value of m:  ");
		int m=sc.nextInt();
		System.out.println("Enter the value of n:  ");
		int n=sc.nextInt();
		int matrix[][]=new int[m][n];
		
		for(int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.println("Enter the value for the matix tabe:  ");
				matrix[i][j]=sc.nextInt();
			}
		}
		
		for( int i=0;i<m;i++)
		{
			for(int j=0;j<n;j++)
			{
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println(" ");
		}
	}

}
