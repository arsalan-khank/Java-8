package com.thread;

public class Main {
	public static void main(String[] args) {
		Runnable run=()-> {
			for(int i=1;i<=10;i++) {
				System.out.println("bye"+"="+i);
			}
		
		};
			
		Thread thread = new Thread(run);
		thread.run();
	}

}
