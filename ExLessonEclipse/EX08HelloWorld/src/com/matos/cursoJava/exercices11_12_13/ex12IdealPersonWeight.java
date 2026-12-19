package com.matos.cursoJava.exercices11_12_13;

import java.util.Scanner;

public class ex12IdealPersonWeight {

	public static void main(String[] args) {
		/* This program will calculate the ideal weight for a person given her or his weight. */
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter your height ");
		double height = scan.nextDouble();
		
		double idealWeight = 72.7 * height - 58;
		
		System.out.println("Your ideal weight is: " + idealWeight);
		
		scan.close();

	}

}
