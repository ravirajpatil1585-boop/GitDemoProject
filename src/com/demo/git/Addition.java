package com.demo.git;

import java.util.Scanner;



public class Addition {

	public static void main(String argu []) {
		
		Scanner sc = new Scanner (System.in);
		
		
		System.out.println("Enter first number");
		int a =sc.nextInt();
		
		System.out.println("Enter Second number");
		int b =sc.nextInt();
		
		int c=a*b;
		System.out.println("Multiplication = " + c);
		
		System.out.println("Enter new number");
		int x=sc.nextInt();
		
		int result = a+b;
		
		System.out.println("Addition :" +result);
		
	}
}
