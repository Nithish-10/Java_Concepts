package com.selenium.corejavabrushup;

import java.util.Scanner;

public class MinAndMaxInArraysOfMatrix {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// TODO Auto-generated method stub
		
		int mat[][]= {{12,5,4},{3,2,6},{11,9,8}};
		int mincolumn = 0;
		int i;
		int j;
		System.out.println("/*****---Example-1---*****/");
		int min=mat[0][0];
		for(  i=0;i<3;i++)
		{
			for( j=0;j<3;j++)
			{
				if(mat[i][j]<min)
				{
					min=mat[i][j];
					mincolumn=j;
				}
			}
		}
		System.out.println("This is the Minimun Number in the Matrix: "+ min);
		System.out.println(min+" is presented in column Number : "+ mincolumn );
		int max=mat[0][mincolumn];
		int k = 0;
		while(k<3)
		{
			if(mat[k][mincolumn]>max)
			{
				max=mat[k][mincolumn];
			}
			k++;
		}
		System.out.println("This is the Maximun Number in the Matrix: "+ max);
	}
	

}


//Step 1: need to find min number
//step 2: need to identify the column of min number
//step 3: find the max number in the identified column
//step 4: 
