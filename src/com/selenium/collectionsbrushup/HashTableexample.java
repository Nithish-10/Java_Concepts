package com.selenium.collectionsbrushup;


import java.util.Hashtable; 
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashTableexample {

	//Hash Map is not synchronized or not thread safe, but Hash Table synchronized or thread safe.
	//Hash Map is allow null keys and null values, but Hash Table is not allow null keys and  null values.
	//Hash Map object values are iterated by using iterator, but Hash Table is the only class other than vector which uses enumerator to iterate the values of hash table object.
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Hashtable<Integer, String> hm=new Hashtable<Integer, String>();
		hm.put(0,"RAM");
		hm.put(1,"SAM");
		hm.put(2,"SAI");
		hm.put(3,"RAMU");
		
		System.out.println(hm);
		
		System.out.println(hm.get(2));
		
		System.out.println("/***********HASH MAP to SET*************/");
		Set s=hm.entrySet();
		Iterator it= s.iterator();
		
		while(it.hasNext())
		{
			Map.Entry mp=(Map.Entry)it.next();// it helps to separate  to print both key and values.
			
			System.out.println(mp.getKey());
			System.out.println(mp.getValue());
		}
	}

}
