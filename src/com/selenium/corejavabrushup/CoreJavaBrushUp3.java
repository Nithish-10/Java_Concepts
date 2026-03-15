package com.selenium.corejavabrushup;

public class CoreJavaBrushUp3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//String is an object that represent a sequence of character.
		////String Literal method
		
		String s="B.E Computer Science Engineering";
		String s1="B.E Computer Science Engineering";
		
		//Using new memory allocating operator
		String s2= new String("Welcome");
		String s3= new String("Welcome");
		
		System.out.println("/*****---Example-1---*****/");
		//Split String
		String s0="B.E Computer Science Engineering";
		String[] splitString=s0.split(" ");
		System.out.println(splitString[0]);
		System.out.println(splitString[1]);
		System.out.println(splitString[2]);
		System.out.println(splitString[3]);
		
		System.out.println("/*****---Example-2---*****/");
		
		//going to remove "Science" while using split concept
		String[] splitString1=s0.split("Science");
		System.out.println(splitString1[0]);
		System.out.println(splitString1[1]);
		//System.out.println(splitString1[2]);
		
		System.out.println("/*****---Example-3---*****/");
		System.out.println(splitString1[0].trim());
		System.out.println(splitString1[1].trim()); //it helps to avoid blank space
		
		//Now going to print the String into character by character.
		System.out.println("/*****---Example-4---*****/");
		
		System.out.println("/*****Now going to print the String into character by character.*****/");
		for(int i=0;i<s0.length();i++) {
			char ch=s0.charAt(i);
			System.out.println(ch);
		}
		
		System.out.println("/*****---Example-5---*****/");
		
		System.out.println("/*****Now going to print the String in reverse order into character by character.*****/");
		for(int i=s0.length()-1;i>=0;i--) {
			char ch=s0.charAt(i);
			System.out.println(ch);
		}
		
	}

}
