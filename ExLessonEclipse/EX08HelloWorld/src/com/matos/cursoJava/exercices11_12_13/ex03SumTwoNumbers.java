package com.matos.cursoJava.exercices11_12_13;

import java.util.Scanner;

public class ex03SumTwoNumbers {

	public static void main(String[] args) {
		/* This program has the objective to ask the user for two numbers than add them and show*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the first number: ");
		int firstNumber = scan.nextInt();
		
		System.out.println("Type the second number: ");
		int secondNumber = scan.nextInt();
		
		System.out.println("The sum of the first number with the second is: " + (firstNumber + secondNumber));
		
		scan.close();

	}

}
