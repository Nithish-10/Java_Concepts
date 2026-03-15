package com.selenium.collectionsbrushup;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//This are the classes are implemented in map interfaces : HashMap, TreeMap, LinkedHashMap.
		
		HashMap<Integer, String> hm=new HashMap<Integer, String>();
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
