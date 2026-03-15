package com.selenium.corejavabrushup;

public class ExceptionDemo {
	
	//Try catch Mechanism.
	//one try block followed by multiple catch blocks.
	//catch block immediately should followed by try block.
	//force fully we going to stop JVM means at that time finally block will not executed.
	
	
	int a=4; 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ExceptionDemo ed=new ExceptionDemo();
		//ed.getClass();
		int b=7;
		int c=0;
		
		try {
			int k=b/c;
			System.out.println(k);
			
			//int arr[]=new int[5];
			//System.out.println(arr[7]);
		}
		
		catch(ArithmeticException et) {
			System.out.println("Arithmetic Exception Error");
		}
		catch(IndexOutOfBoundsException io) {
			System.out.println("IndexOutOfBounds Exception Error");
		}
		catch(Exception e) {
			System.out.println("Error");
		}
		finally
		{
			//This block is executed irrespective of exception thrown or not
			System.out.println("Successfully Completed!");
		}
	}

}
