package com.selenium.corejavabrushup;

public class FunctionOverLoading {
	
	//FunctionOverLoading
	
	//Neither Arguments should be different or argument data type should be different.
	
	public void getData(int a)
	{
		System.out.println(a);
	}
	
	public void getData(String a,int b)
	{
		System.out.println(a+" "+b);
	}
	public void getData(int a,int b)
	{
		System.out.println(a+" "+b);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FunctionOverLoading gt=new FunctionOverLoading();
		gt.getData(456);
		gt.getData("hello",123);
		gt.getData(455,456);
	}

}
