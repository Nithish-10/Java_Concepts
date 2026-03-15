package com.selenium.corejavabrushup;

import org.testng.annotations.Test;

public class PS_Inheritance2 extends PS_Inheritance1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	}
	
	
	@Test
	public void testrun() {
		
		PS_Inheritance3 obj = new PS_Inheritance3(3);
		int a = 3;
		doThis();// parent class method
		
		PS_Inheritance3.increment(a);
		PS_Inheritance3.decrement(a);
		
		PS_Inheritance4 obj1 = new PS_Inheritance4(a);
		
		
	}
	
	
}
