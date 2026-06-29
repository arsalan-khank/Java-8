package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class UseStream {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(1,2,3,4,5,7,8,9,6,2);
		List<Integer> collect = list.stream()
				.filter(n->n%2==0)
				.distinct()
				.sorted((a,b)->a-b)
				.limit(3)
				.skip(2)
				.collect(Collectors.toList());
		System.out.println(collect);
		
		Integer stream = Stream.iterate(0,x->x+1)
				.limit(101)
				.filter(x->x%2==0)
                .skip(1)
                .sorted((a,b)->b-a)
                .peek(System.out::println)
                .max((a,b)->a-b).get();
		        
//				.collect(Collectors.toList());
		System.out.println(stream);
		
	}
}