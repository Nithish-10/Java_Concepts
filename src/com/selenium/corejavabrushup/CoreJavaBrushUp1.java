package com.selenium.corejavabrushup;

public class CoreJavaBrushUp1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=5;
		String name="I am Nithish";
		char ch='n';
		double dec=8.55;
		boolean card=true;
		
		System.out.println("/*****PRINT THE ABOVE VALUES*****/");
		System.out.println(num+" is the value stored in the nym variable");
		System.out.println(name);
		System.out.println(ch);
		System.out.println(dec);
		System.out.println(card);
		
		//ARRAYS//
		System.out.println("/*****TOPIC OF ARRAYS*****/");
		int []arr=new int[5];  // declaring array and also allocating memory
		arr[0] = 1;
		arr[1] = 2;
		arr[2] = 3;
		arr[3] = 4;
		arr[4] = 5;
		System.out.println(arr[0]);
		
		int [] arr1={1,2,3,4,5,6,7,8,9,10};
		System.out.println(arr1[2]);
		
		System.out.println("/*****LOOPING CONCEPTS*****/");
		
		System.out.println("/*****---For Loop---*****/");
		
		System.out.println("/*****---Example-1---*****/");
		for(int i=0;i<arr.length;i++)
		{
			System.out.println(arr[i]);
		}
		System.out.println("/*****---Example-2---*****/");
		for(int i=0;i<arr1.length;i++)
		{
			System.out.println(arr1[i]);
		}
		
		System.out.println("/*****---Example-3---*****/");
		String []names= {"ram","sam","somu"};
		for(int i=0;i<names.length;i++)
		{
			System.out.println(names[i]);
		}
		System.out.println("/*****---Example-4---*****/");
		String []name1= {"ram","sam","somu","data"};
		for( String s : name1)
		{
			System.out.println(s);
		}  
		
	}

}
