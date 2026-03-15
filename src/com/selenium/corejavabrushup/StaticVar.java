package com.selenium.corejavabrushup;

public class StaticVar {
	
	//instance variables
	String name;
	String address;
	//Static variable or Class variables  //this variable is not dependent on instance variable 
	// when ever you declare a variable in static then that variable is to be part of class but not a part of object. purely belong to class.
	static String city="Banglore";
	static int i=0;
	
	//Static Block
	static {
		city="chennai";
		i=0;
	}
	public StaticVar(String name, String address) //the variables which comes under constructor are called local variables.
	{
		this.name=name;
		this.address=address;
		i++;
		System.out.println(i);
		
	}
	public void getaddress()
	{
		System.out.println(address+" "+city);
	}
	public static void getcity() {
		System.out.println(city);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StaticVar obj=new StaticVar("bob","trt");
		StaticVar obj1=new StaticVar("ram","AJJ");
		StaticVar obj2=new StaticVar("ram","AJJ");
		obj.getaddress();
		obj1.getaddress();
		StaticVar.getcity();
		
	}
	

}
