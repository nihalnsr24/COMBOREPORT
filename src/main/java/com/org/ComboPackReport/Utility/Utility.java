package com.org.ComboPackReport.Utility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Utility {
	private static SimpleDateFormat dateFormat = null;
	public static final String DATE_FORMAT_YEAR_MONTH_DAY = "yyyyMMdd";
	public static void main(String args []) {
		
		Utility.getDate();
	}
	
	public static String getDate() {
		String date = null ;
		
		Date begning ,end;
		
		Calendar calendar=Calendar.getInstance();
		calendar.setTime(new Date());
		dateFormat = new SimpleDateFormat(DATE_FORMAT_YEAR_MONTH_DAY);
		
		String Date=String.valueOf(calendar.get(Calendar.YEAR))+String.valueOf(calendar.get(Calendar.MONTH))+String.valueOf(calendar.get(Calendar.DAY_OF_MONTH));
		
		System.out.println("Date::" + Date);
		String dateText = dateFormat.format(new Date());
		return dateText;
		
	}

	   public static String getCurrentDate() 
	   {
		 String date1=null;
		 Date date = new Date();
		 String modifiedDate= new SimpleDateFormat("yyyy-MM-dd").format(date);		
		 System.out.println("date current" +modifiedDate);
		 return modifiedDate;
		}
	    
	   public static String getFirstDayOfMonth() 
	   {
		 
		   Calendar cal = Calendar.getInstance();
		   int month_D= cal.get(Calendar.DAY_OF_MONTH);
		   if(month_D==1 ||month_D==01) {
			   cal.add(Calendar.DATE,-1);
		   }
		   
		   cal.set(Calendar.DAY_OF_MONTH, 1);
		   SimpleDateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
		   String formatted = format1.format(cal.getTime());
		   System.out.println("formatted"+formatted);
		  
		   return formatted;
		}
	

}
