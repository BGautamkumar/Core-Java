package com.javavcube;

public class Demo1 {

    // Static block executes automatically
    static {
        new Demo1();   // Object created here
    }

    // Constructor
    Demo1() {
        method1();
        method2();
        method3();
        method4();
    }

    void method1() {
        System.out.println("This is Instance Method 1");
    }

    void method2() {
        System.out.println("This is Instance Method 2");
    }

    void method3() {
        System.out.println("This is Instance Method 3");
    }

    void method4() {
        System.out.println("This is Instance Method 4");
    }

    public static void main(String[] args) {
        // No object created here
    }
}