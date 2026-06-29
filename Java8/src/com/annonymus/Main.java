package com.annonymus;

public class Main {
public static void main(String[] args) {
	Student student = new Student() {
		
		@Override
		public String sum() {
			return "hyy";
		}
		
		@Override
		public String run() {
			return "bye";
		}
	};
	System.out.println(student.run());
	System.out.println(student.sum());
	
}
}
