package com.selenium.demopack;

public class ChildEmirites extends ParentAirCraft{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChildEmirites c= new ChildEmirites();
		c.Engine();
		c.SafetyGuidelines();
		c.bodyColor();
		//ParentAirCraft p=new ChildEmirites();
	}

	@Override
	public void bodyColor() {
		// TODO Auto-generated method stub
		System.out.println("Yellow color of the body");
	}

}
