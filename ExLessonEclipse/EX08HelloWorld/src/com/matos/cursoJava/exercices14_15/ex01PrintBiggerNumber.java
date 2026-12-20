package com.matos.cursoJava.exercices14_15;
import java.util.Scanner;
public class ex01PrintBiggerNumber {

	public static void main(String[] args) {
		/* This program should ask the user for two numbers and print the biggest of them*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the first number:");
		int firstNumber = scan.nextInt();

		System.out.println("Type the second number:");
		int secondNumber = scan.nextInt();
		
		//After having both numbers lets compare and if throw a message
		
		if(firstNumber > secondNumber) {
			System.out.println(firstNumber + " is the biggest number");
		}else if (firstNumber < secondNumber) {
			System.out.println(secondNumber + " is the biggest number");
		}else {
			System.out.println("Numbers are the same.");
		}
		
		scan.close();

	}

}
