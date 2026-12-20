package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex05AvgMark {

	public static void main(String[] args) {
		/* The program should as the user for 2 marks
		 * calculate the avg 
		 * answer with approved, failed or approved with distinction*/
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the first mark:");
		int firstNumber = scan.nextInt();

		System.out.println("Type the second mark:");
		int secondNumber = scan.nextInt();
		
		int avgMark = (firstNumber + secondNumber)/2;
		
		//After having both numbers lets compare and if throw a message
		System.out.print("Average mark: " + avgMark);
		
		if(avgMark < 7) {
			System.out.println("(Failed)");
			
		}else if (avgMark < 10 || avgMark > 10) {
			System.out.println("(Approved)");
			
		}else {
			System.out.println("(Approved with distinction!)");
		}
		
		
		scan.close();

	}

}
