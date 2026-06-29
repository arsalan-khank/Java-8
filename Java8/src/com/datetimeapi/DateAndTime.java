package com.datetimeapi;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;

public class DateAndTime {
	public static void main(String[] args) {
		LocalDate now = LocalDate.now();
		System.out.println(now);
		
		LocalDateTime now2 = LocalDateTime.now();
		System.out.println(now2);
		
		LocalDate of = LocalDate.of(2004, 7, 17);
		System.out.println(of);
		int dayOfMonth = now.getDayOfMonth();
		DayOfWeek dayOfWeek = now.getDayOfWeek();
		int dayOfYear = now.getYear();
		Month month = now.getMonth();
		
		
		System.out.println(dayOfMonth);
		System.out.println(dayOfWeek);
		System.out.println(month);
		System.out.println(dayOfYear);
		
	}

}
