package com.selenium.corejavabrushup;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Current Date and Current Time
		
		Date d=new Date(); //Standard format  given by date class
		System.out.println(d.toString());
		
		SimpleDateFormat sdf=new SimpleDateFormat("MM/dd/YYYY");
		System.out.println(sdf.format(d));
		
		SimpleDateFormat sd=new SimpleDateFormat("MM/dd/YYYY hh:mm:ss");
		System.out.println(sd.format(d));
	}

}
