package com.examcodes;

public class Nullify {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("Finalize Invoked");
	}

	public static void main(String[] args) {
		Nullify s1 = new Nullify();
		Nullify s2 = new Nullify();
		
		//Nullifying the object
		s1 = null;
		s2 = null;
		
		Nullify s3 = new Nullify();
		Nullify s4 = new Nullify();
		
		//Reassign the object
		s3 = s4;
		
		//Anonymous the object
		new Nullify();
		System.gc();
	}
	
	void show() {
		Nullify s5 = new Nullify();
	}

}
