package com.selenium.collectionsbrushup;

import java.util.ArrayList;

public class ArrayListexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// ArrayList, LinkedList, Vector - All this 3 classes can accept duplicate values
		//Array have fixed size  where as array list can grow dynamically
		//you can access and insert any values in any index.
		
		ArrayList<Integer> a=new ArrayList<Integer>();
		a.add(4556);
		a.add(7896);
		System.out.println(a);
		
		ArrayList<String> b=new ArrayList<String>();
		b.add("RAM");
		System.out.println(b);
		b.add("SOMU");
		System.out.println(b);
		b.add(0, "SAM");
		System.out.println(b);
		b.add("RAMU");
		System.out.println(b);
		/*
		b.remove(1);// RAM removed
		System.out.println(b);
		b.remove("RAMU");// RAMU removed
		System.out.println(b);
		*/
		System.out.println(b.get(1)); // it helps to get the value in index position 1
		
		System.out.println(b.contains("Roy")); //it help to find the String is available or not.
		
		System.out.println(b.indexOf("RAM")); //it helps to find the String index position.
		
		System.out.println(b.isEmpty()); //not empty return FALSE or else return TRUE.
		
		System.out.println(b.size());
	}

}
