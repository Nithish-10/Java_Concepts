package com.selenium.corejavabrushup;

public class FunctionOverriding1 extends  FunctionOverriding{
	//Function OverRiding Concepts
	//Both the method have same name, same argument or parameter, same return type
	public void AudioSystem()
	{
		System.out.println("New AudioSystem code generated");
	}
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
		FunctionOverriding pt=new FunctionOverriding1();
		FunctionOverriding1 ch=new FunctionOverriding1();
		ch.Color();
		pt.Brakes();
		pt.Gear();
		pt.AudioSystem();
		
		
	}

}
