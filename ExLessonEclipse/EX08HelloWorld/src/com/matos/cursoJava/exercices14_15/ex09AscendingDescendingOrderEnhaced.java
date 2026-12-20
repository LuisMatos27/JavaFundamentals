package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex09AscendingDescendingOrderEnhaced {

	public static void main(String[] args) {
		/* This program as to ask the user for 3 numbers and show them in descending order*/
		Scanner scan = new Scanner(System.in);
		int maxNumber = 0;
		int mediumNumber = 0;
		int lowestNumber = 0;
		
		System.out.println("Type the first number:");
		int firstNumber = scan.nextInt();

		System.out.println("Type the second number:");
		int secondNumber = scan.nextInt();
		
		System.out.println("Type the third number:");
		int thirdNumber = scan.nextInt();
		
		//Logic for the descending order || the diference between > and >= is to make sure you count equal digits
		//Note: Think about edge cases
		
		if(firstNumber >= secondNumber && firstNumber >= thirdNumber) {
			maxNumber = firstNumber;
			if(secondNumber > thirdNumber) {
				mediumNumber = secondNumber;
				lowestNumber = thirdNumber;
			}else {
				mediumNumber = thirdNumber;
				lowestNumber = secondNumber;
			}
			
		}else if (secondNumber > firstNumber && secondNumber > thirdNumber) {
			maxNumber = secondNumber;
			if(firstNumber > thirdNumber) {
				mediumNumber = firstNumber;
				lowestNumber = thirdNumber;
			}else {
				mediumNumber = thirdNumber;
				lowestNumber = firstNumber;
			}
			
		}else {
			maxNumber = thirdNumber;
			if(secondNumber > firstNumber) {
				mediumNumber = secondNumber;
				lowestNumber = firstNumber;
			}else {
				mediumNumber = firstNumber;
				lowestNumber = secondNumber;
			}
		}
		
		System.out.println("Descending Order: " + maxNumber + " " + mediumNumber + " " + lowestNumber);
		
		scan.close();

	}

}
