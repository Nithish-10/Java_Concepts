package com.selenium.corejavabrushup;

import java.util.Scanner;

public class ArraysDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// TODO Auto-generated method stub
		
		//ARRAYS CONCEPTS
		// If you want to store multiple values of same data type is called arrays
		
		System.out.println("/*****---Example-1---*****/");
		int []a=new int [5];
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;
		System.out.println("/*****---Example-2---*****/");
		for(int i=0;i<a.length;i++)
		{
			System.out.println(a[i]);
		}
		
		
		System.out.println("/*****---Example-3---*****/");
		System.out.println("Enter the size of array: ");
		int size=sc.nextInt();
		int []arr=new int[size];
		System.out.println("Enter " + size + " elements:");
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=sc.nextInt();
			
		}
		System.out.println("Stored values: ");
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		
		
	}

}
