package com.comparater;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Main {
	public static void main(String[] args) {
		/*
		 * List<Integer> list=new ArrayList<>(); list.add(1); list.add(2); list.add(3);
		 * Collections.sort(list,(a ,b) -> b-a); System.out.println(list);
		 */
		
		
			Set<Integer> set =new TreeSet<Integer>((a,b)->b-a);
			set.add(4);
			set.add(3);
			set.add(5);
			System.out.println(set);
			
	}
}
	class demo implements Comparator{

		@Override
		public int compare(Object o1, Object o2) {
			// TODO Auto-generated method stub
			return (Integer)o1-(Integer)o2;
		}
		
	}


