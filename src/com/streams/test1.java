package com.streams;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;


public class test1 {
@Test
	public void regular()
	{
		ArrayList<String> names=new ArrayList<String>();
		names.add("Ram");
		names.add("Sam");
		names.add("Don");
		names.add("Sai");
		names.add("Arun");
		int count=0;
		for(int i=0;i<names.size();i++)
		{
			String actual= names.get(i);
			if(actual.startsWith("A"))
			{
				count++;
			}
			
		}
		System.out.println(count);
	}
	@Test
	
	public void streamFilterf()
	{
		ArrayList<String> names=new ArrayList<String>();
		names.add("Ram");
		names.add("Adam");
		names.add("Don");
		names.add("Sai");
		names.add("Arun");
		
		//there is not life for intermediate operation if there is no terminal operations
		//terminal operation will execute only if intermediate operation (filter) returns true.
		//we can create stream 
		//how to use filter in stream API
		
		long c = names.stream().filter(s ->  s.startsWith("A")).count();
		System.out.println(c);
		
//		//Stream.of("Ram","Adam","Sam","Don","Sasi").filter(s ->  s.startsWith("S")).count();
		
		long d = Stream.of("Ram","Adam","Sam","Son","Sasi").filter(s -> 
		{ 
			return s.startsWith("S"); 
		}).count();

		System.out.println(d);
		
		//print all names in array list
		System.out.println("****************limit()*********************");
		//names.stream().filter(s-> s.length()>3).forEach(s->System.out.println(s));
		names.stream().filter(s-> s.length()>3).limit(1).forEach(s->System.out.println(s));
	}
	
	@Test
	public void streamMap()
	{
		ArrayList<String> names1=new ArrayList<String>();
		names1.add("Ramu");
		names1.add("Hari");
		names1.add("Arun");
		names1.add("Rama");
		
		//print names of  with upper case
		System.out.println("****************uppercase*********************");
		Stream.of("Rama","Adam","Sam","Son","Sasi").filter(s-> s.endsWith("a")).map(s -> s.toUpperCase())
		.forEach(s->System.out.println(s));
		
		
		//print names which have first letter as a with uppercase and sorted 
		System.out.println("****************sorted*********************");
		List<String> names= Arrays.asList("Rama","Adam","Sam","Sonu","Sasi");
		names.stream().filter(s-> s.startsWith("S")).sorted().map(s -> s.toUpperCase()).forEach(s->System.out.println(s));
		
		System.out.println("*****************Concat********************");
		Stream<String> newStream = Stream.concat(names.stream(), names1.stream());
//		newStream.sorted().forEach(s->System.out.println(s));
		
		System.out.println("*****************Match********************");		
		boolean flag = newStream.anyMatch(s->s.equalsIgnoreCase("Rama"));
		System.out.println(flag);
		Assert.assertTrue(flag);
		System.out.println("*************************************");
	}
	
	@Test
	public void streamCollect() 
	{
		
		System.out.println("***************streamCollect**********************");
		List<String> ls=Stream.of("Rama","Adam","Sam","Son","Sasi").filter(s-> s.endsWith("a")).map(s -> s.toUpperCase())
				.collect(Collectors.toList());
		System.out.println(ls.get(0));
		
		System.out.println("*****************Numbers********************");
		List<Integer>num= Arrays.asList(3,4,8,7,1,9,2,5,6,7);
		//print unique numbers
		//sort the arrays
		
		//num.stream().distinct().forEach(s->System.out.println(s));
		List<Integer>li=num.stream().distinct().sorted().collect(Collectors.toList());
		System.out.println(li.get(2));
	}
}
