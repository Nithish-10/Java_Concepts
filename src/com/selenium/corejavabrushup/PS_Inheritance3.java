package com.selenium.corejavabrushup;

public class PS_Inheritance3 extends PS_Inheritance4 {
	

	
	public PS_Inheritance3(int a) {
		super(a);
		// TODO Auto-generated constructor stub
	}
	int a;
	
	public static void increment( int a) {
		a++;
		System.out.println(a);
	}
	public static int decrement(int a) {
		a--;
		
		return a;
	}
}
