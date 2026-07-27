package com.javavcube;

public class Student {
	public static void main(String[] args) throws ClassNotFoundException{
		System.out.println("Main method Started! ");
		
	System.out.println(Class.forName("com.javaintro.HelloWorld"));
	    System.out.println(Class.forName("java.lang.String"));
	    System.out.println(Class.forName("java.lang.System"));
	    
	System.out.println(Class.forName("com.mysql.cj.jdbc.Driver"));
	}
}
