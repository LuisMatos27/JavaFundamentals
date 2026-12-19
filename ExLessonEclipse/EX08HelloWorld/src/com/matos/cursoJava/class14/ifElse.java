package com.matos.cursoJava.class14;

import java.util.Scanner;

public class ifElse {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		
//		System.out.println("Age: ");
//		int age = scan.nextInt();
//		
//		if(age >= 18) {
//			System.out.println("is an adult!");
//		}else {
//			System.out.println("is not Adult!10");
//		}
		
		
		
		System.out.println("Enter a value");
		double value = scan.nextDouble();
		
		if(value <= 10) {
			System.out.println("Cheap,buy!");
		}else if(value > 10 && value < 15) {
			System.out.println("Bargain Discount!");
		}else if(value >= 15 && value < 17) {
			System.out.println("Research better!");
		}else {
			System.out.println("Too expensive!");
		}
		
		
		scan.close();
	}

}
