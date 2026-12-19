package com.matos.cursoJava.exercices11_12_13;

import java.util.Scanner;

public class ex04AvgSchoolMarks {

	public static void main(String[] args) {
		/* This program has the objective to ask the user for four marks
		 *  than show the average mark and them and show on the console*/
		
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Type the first mark: ");
		double firstNumber = scan.nextDouble();
		
		System.out.println("Type the second mark: ");
		double secondNumber = scan.nextDouble();
		
		System.out.println("Type the third mark: ");
		double thirdNumber = scan.nextDouble();
		
		System.out.println("Type the fourth mark: ");
		double fourthNumber = scan.nextDouble();
		
		//after having the marks we need to internally calculate the average and store in a variable
		
		double avgMark = (firstNumber + secondNumber + thirdNumber + fourthNumber) / 4;
		
		System.out.println("The average mark for this student was: " + avgMark);
		
		scan.close();
	}

}
