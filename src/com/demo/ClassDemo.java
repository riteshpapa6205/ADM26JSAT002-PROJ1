package com.demo;

public class ClassDemo {
	int age;
	String name;
	
	public ClassDemo(int age, String name) {
		
		this.age=age;
		this.name=name;
		System.out.println("Parameterized Constructor executed");
	}
	public ClassDemo() {
		System.out.println("Default constructor executed");
	}
	
	public void show () {
		System.out.println("Age:::"+ age + "Name:::"+name);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ClassDemo c1 = new ClassDemo();
		c1.show();
		
		ClassDemo c2 = new ClassDemo(22, "Ritesh");
		c2.name= "pradip";
		c2.show();
		
		ClassDemo c3 = new ClassDemo(23, "Aditya");
		c3.show();

	}

}
