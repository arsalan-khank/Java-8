package com.predicate;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class Main {
	public static void main(String[] args) {
	//Predicate<Integer> even=x-> x%2==0;
//	List<Integer> l=Arrays.asList(1,2,3,4);
//	for(Integer i:l) {
//		if(even.test(i)) {
//		System.out.println(i);
//	}
//	}
	
	Predicate<String>str=x->x.toLowerCase().charAt(0)=='v';
	Predicate<String>st=x->x.toLowerCase().charAt(x.length()-1)=='n';
	Predicate<String> and = str.or(st);
	System.out.println(and.test("arsalan"));
	
	}
}
