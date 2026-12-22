package com.matos.cursoJava.exercices14_15;

import java.util.Scanner;

public class ex14BracketsAvgApprovedOrNot {
		
	public static void main(String[] args) {
		/* This program asks 2 notes calculates the AVG, check the brackets for the AVG mark and approve or fail the student*/
		
		Scanner scan = new Scanner(System.in);
		String grade ="";
		
		System.out.println("Type your first mark?");
		double firstMark = scan.nextDouble();
		
		System.out.println("Type your first mark?");
		double secondMark = scan.nextDouble();

		Double avg = (firstMark + secondMark) / 2;
		
		
		if (avg > 0 && avg <= 4) {
			grade = "E";
			
		}else if(avg > 4 && avg <= 6 ) {
			grade = "D";
			
		}else if(avg > 6 && avg <= 7.5) {
			grade = "C";
		}else if(avg > 7.5 && avg <= 9) {
			grade = "B";
		}else if(avg > 9 && avg <= 10) {
			grade = "A";
		}else {
			System.out.println("Invalid AVG mark! onlyy 1-10 marks");
			grade = "Invalid!";
			firstMark = 0;
			secondMark = 0;
			avg = 0.0;
		}
		
		
		
		switch (grade) {
		case "A":
		case "B":
		case "C":
			System.out.println("Mark1: " + firstMark);
			System.out.println("Mark2: " + secondMark);
			System.out.println("AVG mark: " + avg);
			System.out.println("Grade: " + grade);
			System.out.println("Result: Approved! ");break;

		default:
			System.out.println("Mark1: " + firstMark);
			System.out.println("Mark2: " + secondMark);
			System.out.println("AVG mark: " + avg);
			System.out.println("Grade: " + grade);
			System.out.println("Result: failed! ");break;
		}
		scan.close();

	}

}
