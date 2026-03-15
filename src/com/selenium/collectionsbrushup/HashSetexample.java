package com.selenium.collectionsbrushup;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//This are the classes are implemented in set interfaces : HashSet, LinkedHashSet, TreeSet.
		//Does not accept duplicate elements.
		//There is no guarantee elements stored in sequential order.. they may store in random order.
		
		HashSet<String> hs=new HashSet<String>();
		
		hs.add("RAM");
		hs.add("SAM");
		hs.add("RAMU");
		hs.add("RAM");
		hs.add("SAI");
		System.out.println(hs);
		
		//hs.remove("SAM");
		//System.out.println(hs);
		System.out.println(hs.isEmpty());
		System.out.println(hs.size());
		
		
		//ITERATOR CONCEPT
		
		Iterator<String> i=hs.iterator();
		System.out.println(i.next());
		System.out.println(i.next());
		System.out.println(i.next());
		
		System.out.println(i.hasNext()); //it help to print next index is present or not..
		
		System.out.println("/**************While example*****************/");
		Iterator<String> i1=hs.iterator();
		while(i1.hasNext())
		{
			System.out.println(i1.next());
		}
	}

}
