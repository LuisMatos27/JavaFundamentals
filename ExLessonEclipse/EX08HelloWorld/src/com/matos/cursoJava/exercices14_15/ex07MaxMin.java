package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex07MaxMin {

	public static void main(String[] args) {
		/* This program should ask the users for 3 numbers and figure which is the biggest and the lowest*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the first number:");
		int firstNumber = scan.nextInt();

		System.out.println("Type the second number:");
		int secondNumber = scan.nextInt();
		
		System.out.println("Type the third number:");
		int thirdNumber = scan.nextInt();
		
		//Logic for the biggest number 
		
		if(firstNumber > secondNumber && firstNumber > thirdNumber) {
			System.out.println(firstNumber + " is the biggest number");
		}else if (secondNumber > firstNumber && secondNumber > thirdNumber) {
			System.out.println(secondNumber + " is the biggest number");
		}else {
			System.out.println(thirdNumber + " is the biggest number");
		}
		
		//logic for the lowest , has to be another if so both run 
		
		if(firstNumber < secondNumber && firstNumber < thirdNumber) {
			System.out.println(firstNumber + " is the lowest number");
		}else if (secondNumber < firstNumber && secondNumber < thirdNumber) {
			System.out.println(secondNumber + " is the lowest number");
		}else {
			System.out.println(thirdNumber + " is the lowestnumber");
		}
		
		scan.close();


	}

}
