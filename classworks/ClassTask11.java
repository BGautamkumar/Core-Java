package com.classworks;

public class ClassTask11 {
	public static void main(String[] args) {
		int money = 100;
		int pencilCost = 8;
		
		int pencils = money/pencilCost;
		int amountLeft = money % pencilCost;
		
		System.out.println("Total pencils = " + pencils);
		System.out.println("Total Amount left = " + amountLeft);
	}
}
