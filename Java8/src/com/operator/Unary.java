package com.operator;

import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class Unary {
	public static void main(String[] args) {
		UnaryOperator<String> un=str-> str.toUpperCase();
		System.out.println(un.apply("hello"));
		
		BinaryOperator<String> bn=(str1,str2)->str1.toUpperCase()+" "+str2.toUpperCase();
		System.out.println(bn.apply("hello", "java"));
	}

}
