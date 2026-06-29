package com.datetimeapi;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

public class ZoneDateTime {
	public static void main(String[] args) {
		ZonedDateTime now = ZonedDateTime.now();
		System.out.println("indian time"+now);
		
		Set<String> set = ZoneId.getAvailableZoneIds();
		System.out.println(set );
		
		ZonedDateTime zonedDateTime = ZonedDateTime.of(2026, 02, 05, 03, 40, 47, 52, ZoneId.of("Australia/Hobart"));
		System.out.println(zonedDateTime+"aus time");
	
	}

}
