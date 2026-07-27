package com.javavcube;

public class TestDemo1 {
	static int a = 10;
	
	static {
		System.out.println("Static block called1 ");
	}
	public static void main(String[] args) {
		System.out.println("main method ! " + a);
	}
	static {
		System.out.println("Static block called2 ");
	}

}
