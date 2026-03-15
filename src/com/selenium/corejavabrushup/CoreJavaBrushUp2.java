package com.selenium.corejavabrushup;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] arr={1,2,3,4,5,6,7,8,9,10};
		
		//the output should be print //2,4,6,8,10
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]%2==0)
			{
				System.out.println(arr[i]);
			}
		}
		
		//ARRAYS LIST
		
		System.out.println("/*****---Example-1---*****/");
		
		ArrayList<String> a=new ArrayList<String>();
		a.add("Sam");
		a.add("ram");
		a.add("ragu");
		a.add("data");
		System.out.println(a);
		
		System.out.println("/*****---Example-2---*****/");
		
		System.out.println(a.get(3));
		
		System.out.println("/*****---Example-3---*****/");
		
		for(int i=0;i<a.size();i++)
		{
			
			System.out.println(a.get(i));
		}
		System.out.println("/*****---Example-4---*****/");
		for(String val:a) {
			System.out.println(val);
		}
		
		//Item is present in ArrayList or not
		System.out.println("/*****---Example-5---*****/");
		boolean z=a.contains("ram");
		System.out.println(z);
		boolean y=a.contains("rat");
		System.out.println(y);
		
		// Converting Array to ArrayList
		System.out.println("/*****---Example-5---*****/");
		
		String []words= {"rat","cat","bat","sat"};
		List<String> nameArrayList = Arrays.asList(words);
		System.out.println(nameArrayList);
		boolean x=nameArrayList.contains("bat");
		System.out.println(x);
		}
}
