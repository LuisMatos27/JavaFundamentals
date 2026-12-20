package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex02ChechPositiveNegative {

	public static void main(String[] args) {
		/* The program has to check whether a number is negative or positive and throw a message with that*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the first number:");
		int number = scan.nextInt();
		
		//After having both numbers lets check if its negative or positive
		
		if(number >= 0) {
			System.out.println(number + " is a positive number!");
		}else {
			System.out.println(number + " is a negative number!");
		}
		
		scan.close();

	}

}
