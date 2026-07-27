package com.examcodes;

public class ExamTest1 {
// Instance Method using print the values
    String empId = "E104";
    String name = "Martin";
    int age = 27;
    double salary = 25000;

    void display() {
        System.out.println("EmpId : " + empId);
        System.out.println("Name  : " + name);
        System.out.println("Age   : " + age);
        System.out.println("Salary: " + salary);
    }

    public static void main(String[] args) {
        ExamTest1 emp = new ExamTest1();
        emp.display();
    }
}