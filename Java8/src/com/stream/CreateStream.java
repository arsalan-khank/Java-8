package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class CreateStream {
	public static void main(String[] args) {
		
	List<String> list = Arrays.asList("mango","orange","banana");
	Stream<String> stream = list.stream();
	
	String arr[]= {"arsalan","hasim","fahad"};
	Stream<String> stream2 = Arrays.stream(arr);
	
	Stream<Integer> str=Stream.of(1,2,3,4);
	}
}
