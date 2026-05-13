package com.demo;
import java.util.Scanner;

public class App1 {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee Id");
		int eId = sc.nextInt();
		
		System.out.println("Enter Ename");
		String ename = sc.next();
		
		System.out.println("Enter Esal ");
		double esal = sc.nextDouble();
		
		System.out.println("Eid :::" + eId + "\n Ename :::"+ ename + "\n Esalary:::"+ esal);

	}

}
