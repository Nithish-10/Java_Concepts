package com.selenium.corejavabrushup;

public class ChildClassInheritancedemo extends ParentClassInheritancedemo {
	
	public void Engine()
	{
		System.out.println("new engine code generated");
	}
	public void Color()
	{
		System.out.println(color);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ParentClassInheritancedemo pt=new ChildClassInheritancedemo();
		ChildClassInheritancedemo ch=new ChildClassInheritancedemo();
		ch.Color();
		pt.Brakes();
		pt.Gear();
		pt.AudioSystem();
		
	}

}
