package com.selenium.corejavabrushup;

public class thisDemo {
	//this refers to current object- object scope lies in class level, here class level variable is a
	int a=2;// globle variable 
	public void getData()
	{
		int a=3;//local variable
		System.out.println("it helps to print globle variable: "+this.a);// it helps to print globle variable
		System.out.println("it helps to print local variable: "+a);// it helps to print local variable
		
		
		int b=a+this.a;
		System.out.println("By ADDING both globale and local variable: "+b);// By ADDING both globale and local variable
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		thisDemo td=new thisDemo();
		td.getData();
	}

}
