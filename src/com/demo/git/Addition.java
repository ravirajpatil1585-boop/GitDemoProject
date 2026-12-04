package com.demo.git;

import java.util.Scanner;



public class Addition {

	public static void main(String argu []) {
		
		Scanner sc = new Scanner (System.in);
		
		
		System.out.println("Enter first number");
		int a =sc.nextInt();
		
		System.out.println("Enter Second number");
		int b =sc.nextInt();
		
		int result=a*b;
		System.out.println("Multiplication = " + result);
		

		int result1 = a+b;
		System.out.println("Addition :" +result1);

		int result2 = a/b;
		System.out.println("Division :" +result2);


		
	}
}
