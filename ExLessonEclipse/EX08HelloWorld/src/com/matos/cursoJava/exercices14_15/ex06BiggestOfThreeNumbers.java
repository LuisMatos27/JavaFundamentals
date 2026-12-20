package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex06BiggestOfThreeNumbers {

	public static void main(String[] args) {
		/* This program should ask the users for 3 numbers and figure which is the biggest*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the first number:");
		int firstNumber = scan.nextInt();

		System.out.println("Type the second number:");
		int secondNumber = scan.nextInt();
		
		System.out.println("Type the third number:");
		int thirdNumber = scan.nextInt();
		
		//After having both numbers lets compare and if throw a message
		
		if(firstNumber > secondNumber && firstNumber > thirdNumber) {
			System.out.println(firstNumber + " is the biggest number");
		}else if (secondNumber > firstNumber && secondNumber > thirdNumber) {
			System.out.println(secondNumber + " is the biggest number");
		}else {
			System.out.println(thirdNumber + " is the biggest number");
		}
		
		scan.close();

	}

}
