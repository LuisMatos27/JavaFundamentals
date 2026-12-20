package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex09AscendingDescendingOrderEnhaced {

		public static void main(String[] args) {
			/* This program as to ask the user for 3 numbers and show them in descending order*/
			Scanner scan = new Scanner(System.in);
			int tempNumber = 0;
			
			
			System.out.println("Type the first number:");
			int firstNumber = scan.nextInt();

			System.out.println("Type the second number:");
			int secondNumber = scan.nextInt();
			
			System.out.println("Type the third number:");
			int thirdNumber = scan.nextInt();
			
			//First fix
			if(firstNumber < secondNumber) {
				tempNumber = firstNumber;
				firstNumber = secondNumber;
				secondNumber = tempNumber;		
			
			}
			//second fix
			if(firstNumber < thirdNumber) {
				tempNumber = firstNumber;
				firstNumber = thirdNumber;
				thirdNumber= tempNumber;		
			
			}
			//third fix
			if(secondNumber < thirdNumber) {
				tempNumber = secondNumber;
				secondNumber = thirdNumber;
				thirdNumber= tempNumber;		
			
			}
			System.out.println("Descending Order: " + firstNumber + " " + secondNumber + " " + thirdNumber);
			
			scan.close();

		}

	}