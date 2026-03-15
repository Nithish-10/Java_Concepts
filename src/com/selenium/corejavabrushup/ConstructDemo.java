package com.selenium.corejavabrushup;

public class ConstructDemo {
	//DEFAULT CONSTRUCTOR//
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//it executes a block of code when ever object is created. It should be return just like a method. it will not return any values. name of constructor is always class name only.
		//when ever you create an object constructor is called
		//compiler will call implicit constructor if you have not defined any constructor block.
		System.out.println("/*****---Example-1--DEFAULT CONSTRUCTOR---*****/");
		ConstructDemo cd=new ConstructDemo();
		System.out.println("/*****---Example-2--PARAMETRIZED CONSTRUCTOR---*****/");
		ConstructDemo pc=new ConstructDemo(4,5);
		ConstructDemo pc1=new ConstructDemo("Hello World");
		
	}
	//DEFAULT CONSTRUCTOR//
	public ConstructDemo()
	{
		System.out.println("i am the constructor");
		System.out.println("i am the constructor set 1");
	}
//	public void getData()
//	{
//		System.out.println("i am the method");
//	}
	
	//PARAMETRIZED CONSTRUCTOR//
	
	public ConstructDemo(int a, int b) {
		System.out.println("i am the Parametrized constructor");
	}
	public ConstructDemo(String str) {
		System.out.println(str);
	}
	
	

}
