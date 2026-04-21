package com.comcast.crm.generic.webdriverutility;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Calendar;
import java.util.Random;

public class JavaUtility {
	
	
	public int getRandomNumber()
	{
		Random rdnm= new Random();
		int rndmno=rdnm.nextInt(5000);
		return rndmno;	
	}	
	public String getSysytemDateYDM()
	{
		 LocalDateTime ldt = LocalDateTime.now();

		SimpleDateFormat sdf= new SimpleDateFormat("yyyy-MM-dd");
		String date=sdf.format(ldt);
		return date;
	}
	
	public String getRequiredDateYYDDMM(int days)
	{
		SimpleDateFormat sim= new SimpleDateFormat("yy-MM-dd");
		Calendar cal=sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate=sim.format(cal.getTime());
		return reqDate;
		
	}
}


