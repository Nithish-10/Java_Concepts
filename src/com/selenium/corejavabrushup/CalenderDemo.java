package com.selenium.corejavabrushup;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class CalenderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Calendar cal= Calendar.getInstance();
		
		SimpleDateFormat sd=new SimpleDateFormat("MM/dd/YYYY hh:mm:ss");
		System.out.println(sd.format(cal.getTime()));
		
		System.out.println(cal.get(Calendar.DAY_OF_MONTH));
		System.out.println(cal.get(Calendar.DAY_OF_WEEK));
		System.out.println(cal.get(Calendar.DAY_OF_WEEK_IN_MONTH));
		System.out.println(cal.get(Calendar.DAY_OF_YEAR));
		System.out.println(cal.get(Calendar.YEAR));
		System.out.println(cal.get(Calendar.AM_PM)); //AM PRINT 0 AND PM PRINT 1
		System.out.println(cal.get(Calendar.MINUTE));
		System.out.println(cal.get(Calendar.SECOND));
	}

}
