package com.selenium.corejavabrushup;

public class MethodsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("/*****---Example-1---*****/");
		MethodsDemo d=new MethodsDemo();
		d.getData();
		
		System.out.println("/*****---Example-2---*****/");
		MethodsDemo d1=new MethodsDemo();
		String name=d1.getData1();
		System.out.println(name);
		
		//Now here we call a method from one class to another class.
		
		System.out.println("/*****--Now here we calling a method from one class to another class.--*****/");
		System.out.println("/*****---Example-3---*****/");
		MethodsDemo2 d2=new MethodsDemo2();
		d2.UsergetData();
		
		System.out.println("/*****---Example-4---*****/");
		MethodsDemo2 d3=new MethodsDemo2();
		String names=d3.UsergetData1();
		System.out.println(names);
		
		System.out.println("/*****--getData2() is a static method, meaning it belongs to the class and does not require an object to be called.--*****/");
		System.out.println("/*****---Example-5---*****/");
		System.out.println(getData2());
	}
	
	//why method-it is a block of code that perform specific task.
	
	//System.out.println("/*****---Example-1---*****/");
	public void getData() {
		System.out.println("hello world...!");
	}
	//System.out.println("/*****---Example-2---*****/");
	public String getData1() {
		return "rat";
	}
	//getData2() is a static method, meaning it belongs to the class and does not require an object to be called.
	//System.out.println("/*****---Example-5---*****/");
		public static String getData2() {
			return "sat";
		}
	
}
