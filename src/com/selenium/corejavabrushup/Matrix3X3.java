package com.selenium.corejavabrushup;

import java.util.Scanner;

public class Matrix3X3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		// TODO Auto-generated method stub
		
		int mat[][]= {{2,5,4},{3,7,6},{1,9,8}};
		
		System.out.println("/*****---Example-1---*****/");
		int min=mat[0][0];
		for( int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(mat[i][j]<min)
				{
					min=mat[i][j];
				}
			}
		}
		System.out.println("This is the Minimun Number in the Matrix: "+ min);
		
		System.out.println("/*****---Example-2---*****/");
		int max=mat[0][0];
		for( int i=0;i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(mat[i][j]>max)
				{
					max=mat[i][j];
				}
			}
		}
		System.out.println("This is the Maximun Number in the Matrix: "+ max);
	}

}
