package com.selenium.corejavabrushup;

public class ChildDemoSuper extends ParentDemoSuper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildDemoSuper cd=new ChildDemoSuper();
		cd.getStringData();
		cd.getData(); // it help to call getData method
	}
	public void getData()
	{
		super.getData(); //I am Parent Class
		System.out.println("CHILD: I am child Class"); //I am child Class
	}
	String name="Sam";
	public void getStringData()
	{
		System.out.println(name); //sam
		System.out.println(super.name); //ram
	}
	
	//CONSTRUCTOR
	
	public ChildDemoSuper() {
		super(); // this should be always be the 1st line // it helps to print the parent class 
		System.out.println("CHILD: this is my child constructor class");
	}

}
